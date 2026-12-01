package com.web.rest.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.web.rest.dto.ReporteVentasResponseDTO;
import com.web.rest.dto.ReporteVentasResponseDTO.PedidoReporteItemDTO;
import com.web.rest.model.DetallePedido;
import com.web.rest.model.Pedido;
import com.web.rest.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReporteService {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter DATETIME_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Autowired
    private PedidoRepository pedidoRepository;

    @Transactional(readOnly = true)
    public ReporteVentasResponseDTO generarReporteVentas(LocalDate fechaInicio, LocalDate fechaFin, String estado) {
        if (fechaInicio == null || fechaFin == null) {
            throw new IllegalArgumentException("Las fechas de inicio y fin son obligatorias.");
        }
        if (fechaInicio.isAfter(fechaFin)) {
            throw new IllegalArgumentException("La fecha de inicio no puede ser posterior a la fecha de fin.");
        }

        LocalDateTime inicio = fechaInicio.atStartOfDay();
        LocalDateTime fin = fechaFin.atTime(LocalTime.MAX);

        List<Pedido> pedidos = pedidoRepository.findByFechaBetweenWithDetails(inicio, fin);

        String estadoNormalizado = (estado == null || estado.isBlank()) ? "TODOS" : estado.trim();
        if (!"TODOS".equalsIgnoreCase(estadoNormalizado)) {
            pedidos = pedidos.stream()
                    .filter(p -> p.getEstado() != null && p.getEstado().name().equalsIgnoreCase(estadoNormalizado))
                    .collect(Collectors.toList());
        }

        List<PedidoReporteItemDTO> items = pedidos.stream().map(this::mapPedido).collect(Collectors.toList());

        BigDecimal ingresosTotales = items.stream()
                .map(i -> i.getTotal() != null ? i.getTotal() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int totalProductos = items.stream()
                .mapToInt(PedidoReporteItemDTO::getCantidadItems)
                .sum();

        BigDecimal ticketPromedio = items.isEmpty()
                ? BigDecimal.ZERO
                : ingresosTotales.divide(BigDecimal.valueOf(items.size()), 2, RoundingMode.HALF_UP);

        ReporteVentasResponseDTO dto = new ReporteVentasResponseDTO();
        dto.setFechaInicio(fechaInicio);
        dto.setFechaFin(fechaFin);
        dto.setEstadoFiltro(estadoNormalizado);
        dto.setTotalPedidos(items.size());
        dto.setTotalProductosVendidos(totalProductos);
        dto.setIngresosTotales(ingresosTotales.setScale(2, RoundingMode.HALF_UP));
        dto.setTicketPromedio(ticketPromedio);
        dto.setPedidos(items);
        return dto;
    }

    @Transactional(readOnly = true)
    public byte[] generarReporteVentasPdf(LocalDate fechaInicio, LocalDate fechaFin, String estado) {
        ReporteVentasResponseDTO reporte = generarReporteVentas(fechaInicio, fechaFin, estado);

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document document = new Document(PageSize.A4.rotate(), 32, 32, 36, 36);
            PdfWriter.getInstance(document, out);
            document.open();

            Color primaryColor = new Color(25, 55, 109);
            Color lightBg = new Color(241, 245, 249);
            Color borderColor = new Color(203, 213, 225);

            Font titleFont = new Font(Font.HELVETICA, 18, Font.BOLD, primaryColor);
            Font subtitleFont = new Font(Font.HELVETICA, 10, Font.NORMAL, Color.DARK_GRAY);
            Font kpiLabelFont = new Font(Font.HELVETICA, 9, Font.BOLD, Color.GRAY);
            Font kpiValueFont = new Font(Font.HELVETICA, 14, Font.BOLD, primaryColor);
            Font thFont = new Font(Font.HELVETICA, 9, Font.BOLD, Color.WHITE);
            Font tdFont = new Font(Font.HELVETICA, 8.5f, Font.NORMAL, Color.BLACK);
            Font tdBoldFont = new Font(Font.HELVETICA, 9, Font.BOLD, Color.BLACK);

            Paragraph title = new Paragraph("LIBRERÍA HUBER — REPORTE DE VENTAS", titleFont);
            title.setAlignment(Element.ALIGN_LEFT);
            document.add(title);

            String filtroTexto = "TODOS".equalsIgnoreCase(reporte.getEstadoFiltro())
                    ? "Todos los estados"
                    : formatearEstado(reporte.getEstadoFiltro());

            Paragraph subtitle = new Paragraph(
                    String.format("Periodo: %s al %s   |   Estado: %s   |   Generado: %s",
                            reporte.getFechaInicio().format(DATE_FMT),
                            reporte.getFechaFin().format(DATE_FMT),
                            filtroTexto,
                            LocalDateTime.now().format(DATETIME_FMT)),
                    subtitleFont);
            subtitle.setSpacingBefore(4);
            subtitle.setSpacingAfter(14);
            document.add(subtitle);

            // Resumen KPI
            PdfPTable kpiTable = new PdfPTable(4);
            kpiTable.setWidthPercentage(100);
            kpiTable.setSpacingAfter(16);
            addKpiCell(kpiTable, "TOTAL PEDIDOS", String.valueOf(reporte.getTotalPedidos()), kpiLabelFont, kpiValueFont, lightBg, borderColor);
            addKpiCell(kpiTable, "INGRESOS TOTALES", "S/ " + reporte.getIngresosTotales(), kpiLabelFont, kpiValueFont, lightBg, borderColor);
            addKpiCell(kpiTable, "TICKET PROMEDIO", "S/ " + reporte.getTicketPromedio(), kpiLabelFont, kpiValueFont, lightBg, borderColor);
            addKpiCell(kpiTable, "UNIDADES VENDIDAS", String.valueOf(reporte.getTotalProductosVendidos()), kpiLabelFont, kpiValueFont, lightBg, borderColor);
            document.add(kpiTable);

            // Tabla de ventas
            PdfPTable table = new PdfPTable(new float[]{1.1f, 2.1f, 2.8f, 1.8f, 2.2f, 4.2f, 1.7f});
            table.setWidthPercentage(100);
            table.setHeaderRows(1);

            String[] headers = {"ID", "Fecha", "Cliente", "Estado", "Método de Pago", "Productos", "Total (S/)"};
            for (String h : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(h, thFont));
                cell.setBackgroundColor(primaryColor);
                cell.setPadding(7);
                cell.setHorizontalAlignment("Total (S/)".equals(h) ? Element.ALIGN_RIGHT : Element.ALIGN_LEFT);
                cell.setBorderColor(primaryColor);
                table.addCell(cell);
            }

            if (reporte.getPedidos().isEmpty()) {
                PdfPCell emptyCell = new PdfPCell(new Phrase("No se registraron ventas en el periodo seleccionado.", tdFont));
                emptyCell.setColspan(7);
                emptyCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                emptyCell.setPadding(16);
                emptyCell.setBorderColor(borderColor);
                table.addCell(emptyCell);
            } else {
                boolean alternate = false;
                for (PedidoReporteItemDTO item : reporte.getPedidos()) {
                    Color rowBg = alternate ? lightBg : Color.WHITE;
                    alternate = !alternate;

                    addDataCell(table, "#" + item.getId(), tdFont, rowBg, borderColor, Element.ALIGN_LEFT);
                    addDataCell(table, item.getFecha() != null ? item.getFecha().format(DATETIME_FMT) : "-", tdFont, rowBg, borderColor, Element.ALIGN_LEFT);
                    addDataCell(table, item.getClienteNombre() + "\n" + item.getClienteEmail(), tdFont, rowBg, borderColor, Element.ALIGN_LEFT);
                    addDataCell(table, formatearEstado(item.getEstado()), tdFont, rowBg, borderColor, Element.ALIGN_LEFT);
                    addDataCell(table, item.getMetodoPago(), tdFont, rowBg, borderColor, Element.ALIGN_LEFT);
                    addDataCell(table, item.getProductosResumen(), tdFont, rowBg, borderColor, Element.ALIGN_LEFT);
                    addDataCell(table, "S/ " + (item.getTotal() != null ? item.getTotal().setScale(2, RoundingMode.HALF_UP) : "0.00"), tdBoldFont, rowBg, borderColor, Element.ALIGN_RIGHT);
                }

                // Fila total
                PdfPCell totalLabel = new PdfPCell(new Phrase("TOTAL DEL PERIODO (" + reporte.getTotalPedidos() + " pedidos)", tdBoldFont));
                totalLabel.setColspan(6);
                totalLabel.setHorizontalAlignment(Element.ALIGN_RIGHT);
                totalLabel.setPadding(8);
                totalLabel.setBackgroundColor(new Color(226, 232, 240));
                totalLabel.setBorderColor(borderColor);
                table.addCell(totalLabel);

                PdfPCell totalVal = new PdfPCell(new Phrase("S/ " + reporte.getIngresosTotales(), tdBoldFont));
                totalVal.setHorizontalAlignment(Element.ALIGN_RIGHT);
                totalVal.setPadding(8);
                totalVal.setBackgroundColor(new Color(226, 232, 240));
                totalVal.setBorderColor(borderColor);
                table.addCell(totalVal);
            }

            document.add(table);
            document.close();
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error al generar el PDF del reporte de ventas: " + e.getMessage(), e);
        }
    }

    private PedidoReporteItemDTO mapPedido(Pedido p) {
        PedidoReporteItemDTO item = new PedidoReporteItemDTO();
        item.setId(p.getId());
        item.setFecha(p.getFecha());
        if (p.getUsuario() != null) {
            item.setClienteNombre(p.getUsuario().getNombres() + " " + p.getUsuario().getApellidos());
            item.setClienteEmail(p.getUsuario().getEmail());
        } else {
            item.setClienteNombre("Cliente");
            item.setClienteEmail("-");
        }
        item.setEstado(p.getEstado() != null ? p.getEstado().name() : "pendiente");
        item.setMetodoPago(p.getMetodoPago() != null ? p.getMetodoPago().getNombre() : "-");
        item.setTotal(p.getTotal() != null ? p.getTotal() : BigDecimal.ZERO);

        List<DetallePedido> detalles = p.getDetalles();
        if (detalles != null && !detalles.isEmpty()) {
            int qty = detalles.stream().mapToInt(DetallePedido::getCantidad).sum();
            String resumen = detalles.stream()
                    .map(d -> (d.getProducto() != null ? d.getProducto().getNombre() : "Producto") + " (x" + d.getCantidad() + ")")
                    .collect(Collectors.joining(", "));
            item.setCantidadItems(qty);
            item.setProductosResumen(resumen);
        } else {
            item.setCantidadItems(0);
            item.setProductosResumen("-");
        }
        return item;
    }

    private void addKpiCell(PdfPTable table, String label, String value, Font labelFont, Font valueFont, Color bg, Color border) {
        PdfPCell cell = new PdfPCell();
        cell.setBackgroundColor(bg);
        cell.setBorderColor(border);
        cell.setPadding(10);
        Paragraph p1 = new Paragraph(label, labelFont);
        Paragraph p2 = new Paragraph(value, valueFont);
        p2.setSpacingBefore(3);
        cell.addElement(p1);
        cell.addElement(p2);
        table.addCell(cell);
    }

    private void addDataCell(PdfPTable table, String text, Font font, Color bg, Color border, int align) {
        PdfPCell cell = new PdfPCell(new Phrase(text != null ? text : "-", font));
        cell.setBackgroundColor(bg);
        cell.setBorderColor(border);
        cell.setPadding(6);
        cell.setHorizontalAlignment(align);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        table.addCell(cell);
    }

    private String formatearEstado(String estado) {
        if (estado == null) return "-";
        return switch (estado.toLowerCase()) {
            case "pendiente" -> "Pendiente";
            case "procesado" -> "Procesado";
            case "enviado" -> "Enviado";
            case "entregado" -> "Entregado";
            case "cancelado_cliente" -> "Cancelado por Cliente";
            case "cancelado_sistema" -> "Cancelado por Sistema";
            case "pago_fallido" -> "Pago Fallido";
            default -> estado;
        };
    }
}

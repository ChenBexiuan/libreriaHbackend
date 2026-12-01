package com.web.rest.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class ReporteVentasResponseDTO {

    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String estadoFiltro;
    private int totalPedidos;
    private int totalProductosVendidos;
    private BigDecimal ingresosTotales;
    private BigDecimal ticketPromedio;
    private List<PedidoReporteItemDTO> pedidos;

    public static class PedidoReporteItemDTO {
        private Integer id;
        private LocalDateTime fecha;
        private String clienteNombre;
        private String clienteEmail;
        private String estado;
        private String metodoPago;
        private int cantidadItems;
        private String productosResumen;
        private BigDecimal total;

        public Integer getId() { return id; }
        public void setId(Integer id) { this.id = id; }
        public LocalDateTime getFecha() { return fecha; }
        public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
        public String getClienteNombre() { return clienteNombre; }
        public void setClienteNombre(String clienteNombre) { this.clienteNombre = clienteNombre; }
        public String getClienteEmail() { return clienteEmail; }
        public void setClienteEmail(String clienteEmail) { this.clienteEmail = clienteEmail; }
        public String getEstado() { return estado; }
        public void setEstado(String estado) { this.estado = estado; }
        public String getMetodoPago() { return metodoPago; }
        public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
        public int getCantidadItems() { return cantidadItems; }
        public void setCantidadItems(int cantidadItems) { this.cantidadItems = cantidadItems; }
        public String getProductosResumen() { return productosResumen; }
        public void setProductosResumen(String productosResumen) { this.productosResumen = productosResumen; }
        public BigDecimal getTotal() { return total; }
        public void setTotal(BigDecimal total) { this.total = total; }
    }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
    public String getEstadoFiltro() { return estadoFiltro; }
    public void setEstadoFiltro(String estadoFiltro) { this.estadoFiltro = estadoFiltro; }
    public int getTotalPedidos() { return totalPedidos; }
    public void setTotalPedidos(int totalPedidos) { this.totalPedidos = totalPedidos; }
    public int getTotalProductosVendidos() { return totalProductosVendidos; }
    public void setTotalProductosVendidos(int totalProductosVendidos) { this.totalProductosVendidos = totalProductosVendidos; }
    public BigDecimal getIngresosTotales() { return ingresosTotales; }
    public void setIngresosTotales(BigDecimal ingresosTotales) { this.ingresosTotales = ingresosTotales; }
    public BigDecimal getTicketPromedio() { return ticketPromedio; }
    public void setTicketPromedio(BigDecimal ticketPromedio) { this.ticketPromedio = ticketPromedio; }
    public List<PedidoReporteItemDTO> getPedidos() { return pedidos; }
    public void setPedidos(List<PedidoReporteItemDTO> pedidos) { this.pedidos = pedidos; }
}

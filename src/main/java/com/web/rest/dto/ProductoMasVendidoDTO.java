package com.web.rest.dto;

import java.math.BigDecimal;

public class ProductoMasVendidoDTO {

    private Integer id;
    private String codigo;
    private String nombre;
    private String marca;
    private String imagenUrl;
    private BigDecimal precio;
    private Long cantidadTotalVendida;

    public ProductoMasVendidoDTO() {
    }

    public ProductoMasVendidoDTO(
            Integer id,
            String codigo,
            String nombre,
            String marca,
            String imagenUrl,
            BigDecimal precio,
            Long cantidadTotalVendida) {

        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.imagenUrl = imagenUrl;
        this.precio = precio;
        this.cantidadTotalVendida =
                cantidadTotalVendida;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Long getCantidadTotalVendida() {
        return cantidadTotalVendida;
    }

    public void setCantidadTotalVendida(
            Long cantidadTotalVendida) {

        this.cantidadTotalVendida =
                cantidadTotalVendida;
    }
}
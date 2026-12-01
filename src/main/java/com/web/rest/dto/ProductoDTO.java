package com.web.rest.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class ProductoDTO {

    private Integer id;

    @NotBlank(message = "El código es obligatorio")
    @Size(
            min = 2,
            max = 50,
            message = "El código debe tener entre 2 y 50 caracteres"
    )
    @Pattern(
            regexp = "^[a-zA-Z0-9_-]+$",
            message = "El código solo puede contener letras, números, guiones y guiones bajos"
    )
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(
            min = 3,
            max = 150,
            message = "El nombre debe tener entre 3 y 150 caracteres"
    )
    @Pattern(
            regexp = ".*[a-zA-ZáéíóúÁÉÍÓÚñÑ].*",
            message = "El nombre debe contener al menos una letra"
    )
    private String nombre;

    @NotBlank(message = "La marca es obligatoria")
    @Size(
            min = 2,
            max = 80,
            message = "La marca debe tener entre 2 y 80 caracteres"
    )
    @Pattern(
            regexp = ".*[a-zA-ZáéíóúÁÉÍÓÚñÑ].*",
            message = "La marca debe contener al menos una letra"
    )
    private String marca;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(
            min = 3,
            max = 500,
            message = "La descripción debe tener entre 3 y 500 caracteres"
    )
    @Pattern(
            regexp = ".*[a-zA-ZáéíóúÁÉÍÓÚñÑ].*",
            message = "La descripción debe contener al menos una letra"
    )
    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(
            value = "0.01",
            message = "El precio debe ser mayor que cero"
    )
    @Digits(
            integer = 10,
            fraction = 2,
            message = "El precio solo puede tener hasta 2 decimales"
    )
    private BigDecimal precio;

    @NotNull(message = "El stock es obligatorio")
    @Min(
            value = 0,
            message = "El stock no puede ser negativo"
    )
    private Integer stock;

    @NotNull(message = "La categoría es obligatoria")
    private Integer idCategoria;

    @NotBlank(message = "La URL de la imagen es obligatoria")
    @Size(
            max = 500,
            message = "La URL de la imagen no puede exceder los 500 caracteres"
    )
    @Pattern(
            regexp = "(?i)^https?://\\S+\\.(jpg|jpeg|png|webp)(\\?\\S*)?$",
            message = "La URL debe comenzar con http/https y apuntar a una imagen jpg, jpeg, png o webp"
    )
    private String imagenUrl;

    public ProductoDTO() {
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }
}
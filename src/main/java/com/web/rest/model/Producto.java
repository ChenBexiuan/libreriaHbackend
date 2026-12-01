package com.web.rest.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "producto")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "El código es obligatorio")
    @Size(
            min = 2,
            max = 50,
            message = "El código debe tener entre 2 y 50 caracteres"
    )
    @Column(
            nullable = false,
            unique = true,
            length = 50
    )
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(
            min = 3,
            max = 150,
            message = "El nombre debe tener entre 3 y 150 caracteres"
    )
    @Column(
            nullable = false,
            length = 150
    )
    private String nombre;

    @NotBlank(message = "La marca es obligatoria")
    @Size(
            min = 2,
            max = 80,
            message = "La marca debe tener entre 2 y 80 caracteres"
    )
    @Column(
            nullable = false,
            length = 80
    )
    private String marca;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(
            min = 3,
            max = 500,
            message = "La descripción debe tener entre 3 y 500 caracteres"
    )
    @Column(
            nullable = false,
            columnDefinition = "TEXT"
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
            message = "El precio debe tener hasta 10 dígitos enteros y 2 decimales"
    )
    @Column(
            nullable = false,
            precision = 12,
            scale = 2
    )
    private BigDecimal precio;

    @NotNull(message = "El stock es obligatorio")
    @Min(
            value = 0,
            message = "El stock no puede ser negativo"
    )
    @Column(nullable = false)
    private Integer stock;

    @Size(
            max = 500,
            message = "La URL de la imagen no puede exceder los 500 caracteres"
    )
    @Column(
            name = "imagen_url",
            length = 500
    )
    private String imagenUrl;

    @NotNull(message = "La categoría es obligatoria")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "id_categoria",
            nullable = false
    )
    private Categoria categoria;

    @CreationTimestamp
    @Column(
            name = "created_at",
            nullable = false,
            updatable = false
    )
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(
            name = "updated_at",
            nullable = false
    )
    private LocalDateTime updatedAt;

    public Producto() {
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

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
package com.web.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CategoriaDTO {

    private Integer id;

    @NotBlank(message = "El nombre de la categoría es obligatorio")
    @Size(
            min = 3,
            max = 50,
            message = "El nombre debe tener entre 3 y 50 caracteres"
    )
    @Pattern(
            regexp = ".*[a-zA-ZáéíóúÁÉÍÓÚñÑ].*",
            message = "El nombre debe contener al menos una letra."
    )
    private String nombre;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(
            min = 3,
            max = 255,
            message = "La descripción debe tener entre 3 y 255 caracteres"
    )
    @Pattern(
            regexp = ".*[a-zA-ZáéíóúÁÉÍÓÚñÑ].*",
            message = "La descripción debe contener al menos una letra."
    )
    private String descripcion;

    public CategoriaDTO() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
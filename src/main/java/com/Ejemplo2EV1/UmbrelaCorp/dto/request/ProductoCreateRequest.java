package com.Ejemplo2EV1.UmbrelaCorp.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoCreateRequest {

    @Positive(message = "El id debe ser mayor a 0")
    private int id;

    @NotBlank(message = "Debe ingresar un nombre")
    @Size(min = 3, max = 100, message = "El nombre no puede tener menos de 3 y más de 100 caracteres")
    private String nombre;
    private String categoria;

    @Positive(message = "El PRECIO debe ser mayor a 0")
    private int precio;
    @Positive(message = "El STOCK debe ser mayor a 0")
    private int stock;
    private String marca;
}

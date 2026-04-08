package com.Ejemplo2EV1.UmbrelaCorp.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoResponse {
    private int id;
    private String nombre;
    private String categoria;
    private int precio;
    private int stock;
    private String marca;
}

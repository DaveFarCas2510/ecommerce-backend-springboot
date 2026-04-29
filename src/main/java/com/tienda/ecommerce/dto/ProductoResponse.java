package com.tienda.ecommerce.dto;

import lombok.*;

@Getter
@AllArgsConstructor
public class ProductoResponse {

    private Long id;
    private String nombre;
    private double precio;
}
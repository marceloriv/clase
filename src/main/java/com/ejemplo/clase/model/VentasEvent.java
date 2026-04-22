package com.ejemplo.clase.model;

import lombok.Data;

@Data
public class VentasEvent {

    private Long idVenta;
    private String producto;
    private Integer cantidad;
    private Double total;

}

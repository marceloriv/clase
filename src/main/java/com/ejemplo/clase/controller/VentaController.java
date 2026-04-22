package com.ejemplo.clase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejemplo.clase.model.VentasEvent;
import com.ejemplo.clase.service.VentaProducer;

@RestController
@RequestMapping("/ventas")
public class VentaController {

    @Autowired
    private VentaProducer ventaProducer;

    @PostMapping
    public void crearVenta(@RequestBody VentasEvent venta) {
        ventaProducer.enviarVentaCreada(venta);
    }

}

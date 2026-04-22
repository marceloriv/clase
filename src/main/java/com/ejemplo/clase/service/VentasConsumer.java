package com.ejemplo.clase.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.ejemplo.clase.config.RabbitMQConfig;
import com.ejemplo.clase.model.VentasEvent;

/*
No se necesita tener el Rabbit para
tener el metodo 
 */
@Service
public class VentasConsumer {

    /*
    Lo que yo ya lo recibi
    Se manda la venta en el formato DTO 
    Cuanod rabbitMQ mande una cola este metodo lo escucha,
    pero para decirle que escucha cola en especifico le 
    decimos que escuche COLA_VENTAS
     */
    @RabbitListener(queues = RabbitMQConfig.COLA_VENTAS)
    public void recibirVenta(VentasEvent venta) {
        System.out.println("Mensaje recibido de RabbitMQ");
        System.out.println(venta.getProducto());
    }
}

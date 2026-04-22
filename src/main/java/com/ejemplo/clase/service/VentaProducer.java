package com.ejemplo.clase.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.ejemplo.clase.config.RabbitMQConfig;
import com.ejemplo.clase.model.VentasEvent;

import lombok.AllArgsConstructor;

/* 
      Es el que toma la mensajeria ya desde la data o el controlador
      y es el encaargo de mandar mensajes a quien lo consuma
 */
@Service
@AllArgsConstructor
public class VentaProducer {

    private final RabbitTemplate rabbitTemplate;

    /*
    Se le dice a la COLA_EXCHANGE (EL EXCHANGE es el encargado de transformalo en formato json)
    a traves de la ROUTING_KEY_VENTAS
    mandar la venta 
     */
    public void enviarVentaCreada(VentasEvent venta) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.COLA_EXCHANGE, RabbitMQConfig.ROUTING_KEY_VENTAS, venta);
        System.out.println("Mensaje Enviado a RabbitMQ");

    }

}

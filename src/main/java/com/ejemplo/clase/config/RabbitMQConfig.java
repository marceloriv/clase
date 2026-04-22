package com.ejemplo.clase.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String COLA_VENTAS = "ventas.cola";
    public static final String COLA_EXCHANGE = "ventas.exchange";
    public static final String ROUTING_KEY_VENTAS = "ventas.exchange";

    /*
    Queue:
    Es donde se crea la cola para poder recibir los menesajes
     */
    @Bean
    public Queue colaVentas() {
        return new Queue(COLA_VENTAS, true);
    }

    /*
    TopicExchange:
    Es el intermediario de los mensajes en rabbitMQ,
    recibe los mensajes , pero no sale de que cola lo esta reciebiendo
     */
    @Bean
    public TopicExchange exchangeVentas() {
        return new TopicExchange(COLA_EXCHANGE);
    }

    /*
     Binding
     Es el que crea la cola 
     la cual gestiona lo que seria la cosa en base a una ecriptacion 
     que le agregamos
     */
    @Bean
    public Binding bindingVentas(Queue colaVenta, TopicExchange intermediario) {
        return BindingBuilder.bind(colaVenta).to(intermediario).with(ROUTING_KEY_VENTAS);
    }

}

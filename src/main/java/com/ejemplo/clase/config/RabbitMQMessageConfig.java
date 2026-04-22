package com.ejemplo.clase.config;

import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQMessageConfig {

    /*
     Jackson2JsonMessageConverter
     Lo permite es tomar el mensaje y poder transformalo
     en un objete modo json
     */
    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    /*
     
     */
}

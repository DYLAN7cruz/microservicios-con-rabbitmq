package com.dylan.cruz.usuarios.messaging.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${rabbitmq.exchange}")
    private String exchange;

    @Value("${rabbitmq.queue}")
    private String queue;

    @Value("${rabbitmq.routing-key}")
    private String routingKey;

    // Declara la cola (durable = sobrevive reinicios de RabbitMQ)
    @Bean
    public Queue usuariosQueue() {
        return new Queue(queue, true);
    }

    // Declara el exchange de tipo Topic
    @Bean
    public TopicExchange usuariosExchange() {
        return new TopicExchange(exchange);
    }

    // Enlaza la cola al exchange con el routing key
    @Bean
    public Binding binding(Queue usuariosQueue, TopicExchange usuariosExchange) {
        return BindingBuilder
                .bind(usuariosQueue)
                .to(usuariosExchange)
                .with(routingKey);
    }

    // Convierte objetos Java a JSON automáticamente
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

    // Configura RabbitTemplate para usar JSON
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }
}

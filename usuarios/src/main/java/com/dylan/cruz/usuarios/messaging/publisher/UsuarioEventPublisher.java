package com.dylan.cruz.usuarios.messaging.publisher;

import com.dylan.cruz.usuarios.messaging.dto.UsuarioEventDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Publisher (Productor) que envía eventos de usuarios a RabbitMQ.
 * Usa el exchange y routing key definidos en application.yaml.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class UsuarioEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange}")
    private String exchange;

    @Value("${rabbitmq.routing-key}")
    private String routingKey;

    /**
     * Publica un evento de usuario al exchange de RabbitMQ.
     *
     * @param evento DTO con los datos del usuario creado
     */
    public void publicarUsuarioCreado(UsuarioEventDTO evento) {
        log.info("[RabbitMQ] Publicando evento '{}' para usuario: {} {}",
                evento.getEvento(), evento.getNombres(), evento.getApellidos());
        rabbitTemplate.convertAndSend(exchange, routingKey, evento);
        log.info("[RabbitMQ] Evento publicado exitosamente en exchange='{}' routingKey='{}'",
                exchange, routingKey);
    }
}

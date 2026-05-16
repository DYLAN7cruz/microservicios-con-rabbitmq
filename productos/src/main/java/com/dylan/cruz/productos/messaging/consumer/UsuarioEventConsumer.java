package com.dylan.cruz.productos.messaging.consumer;

import com.dylan.cruz.productos.messaging.dto.UsuarioEventDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * Consumer (Consumidor) que escucha eventos de usuarios desde RabbitMQ.
 *
 * Cuando el microservicio 'usuarios' crea un nuevo usuario,
 * este listener recibe el evento de forma asíncrona y lo procesa.
 */
@Slf4j
@Component
public class UsuarioEventConsumer {

    /**
     * Escucha la cola "productos.usuarios.creados" y procesa cada mensaje recibido.
     * Spring AMQP convierte el JSON automáticamente al tipo UsuarioEventDTO.
     *
     * @param evento DTO deserializado del mensaje JSON
     */
    @RabbitListener(queues = "${rabbitmq.queue}")
    public void procesarUsuarioCreado(UsuarioEventDTO evento) {
        log.info("==========================================");
        log.info("[RabbitMQ Consumer] Evento recibido: {}", evento.getEvento());
        log.info("[RabbitMQ Consumer] Usuario ID    : {}", evento.getId());
        log.info("[RabbitMQ Consumer] Nombre        : {} {}", evento.getNombres(), evento.getApellidos());
        log.info("[RabbitMQ Consumer] Email         : {}", evento.getEmail());
        log.info("==========================================");

        // Aquí puedes agregar lógica real, por ejemplo:
        // - Reservar stock para el nuevo usuario
        // - Crear un carrito de compras
        // - Enviar una notificación interna
    }
}

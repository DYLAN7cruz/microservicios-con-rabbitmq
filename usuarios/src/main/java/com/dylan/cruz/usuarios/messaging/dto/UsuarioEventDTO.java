package com.dylan.cruz.usuarios.messaging.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

/**
 * DTO del evento publicado a RabbitMQ cuando se crea un nuevo usuario.
 * Implementa Serializable como buena práctica para mensajería.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioEventDTO implements Serializable {

    private UUID id;
    private String nombres;
    private String apellidos;
    private String email;
    private String evento; // Ej: "USUARIO_CREADO"
}

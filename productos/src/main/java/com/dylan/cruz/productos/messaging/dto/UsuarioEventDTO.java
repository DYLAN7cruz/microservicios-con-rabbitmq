package com.dylan.cruz.productos.messaging.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

/**
 * DTO que representa el evento recibido desde el microservicio usuarios.
 * Debe tener los mismos campos que el DTO del productor.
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

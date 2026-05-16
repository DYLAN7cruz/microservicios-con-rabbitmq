package com.dylan.cruz.usuarios.service;

import com.dylan.cruz.usuarios.dto.UsuarioPatchDTO;
import com.dylan.cruz.usuarios.dto.UsuarioRequestDTO;
import com.dylan.cruz.usuarios.dto.UsuarioResponseDTO;
import com.dylan.cruz.usuarios.entity.Usuario;
import com.dylan.cruz.usuarios.exception.UsuarioNotFoundException;
import com.dylan.cruz.usuarios.mapper.UsuarioMapper;
import com.dylan.cruz.usuarios.messaging.dto.UsuarioEventDTO;
import com.dylan.cruz.usuarios.messaging.publisher.UsuarioEventPublisher;
import com.dylan.cruz.usuarios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final UsuarioEventPublisher usuarioEventPublisher;

    // GET - Listar todos con paginación
    @Transactional(readOnly = true)
    public Page<UsuarioResponseDTO> listarTodos(Pageable pageable) {
        return usuarioRepository.findAll(pageable)
                .map(usuarioMapper::toResponseDTO);
    }

    // GET by ID
    @Transactional(readOnly = true)
    public UsuarioResponseDTO obtenerPorId(UUID id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException(id));
        return usuarioMapper.toResponseDTO(usuario);
    }

    // GET by name or email con paginación
    @Transactional(readOnly = true)
    public Page<UsuarioResponseDTO> buscarPorNombreOEmail(String keyword, Pageable pageable) {
        return usuarioRepository.buscarPorNombreOEmail(keyword, pageable)
                .map(usuarioMapper::toResponseDTO);
    }

    // POST - Crear
    @Transactional
    public UsuarioResponseDTO crear(UsuarioRequestDTO dto) {
        Usuario usuario = usuarioMapper.toEntity(dto);
        Usuario guardado = usuarioRepository.save(usuario);

        // Publicar evento a RabbitMQ de forma asíncrona
        UsuarioEventDTO evento = UsuarioEventDTO.builder()
                .id(guardado.getId())
                .nombres(guardado.getNombres())
                .apellidos(guardado.getApellidos())
                .email(guardado.getEmail())
                .evento("USUARIO_CREADO")
                .build();
        usuarioEventPublisher.publicarUsuarioCreado(evento);

        return usuarioMapper.toResponseDTO(guardado);
    }

    // PUT - Actualizar completo
    @Transactional
    public UsuarioResponseDTO actualizar(UUID id, UsuarioRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException(id));
        usuarioMapper.updateEntityFromDTO(dto, usuario);
        Usuario actualizado = usuarioRepository.save(usuario);
        return usuarioMapper.toResponseDTO(actualizado);
    }

    // DELETE - Eliminar
    @Transactional
    public void eliminar(UUID id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException(id));
        usuarioRepository.delete(usuario);
    }

    // PATCH - Actualizar parcial
    @Transactional
    public UsuarioResponseDTO actualizarParcial(UUID id, UsuarioPatchDTO dto) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException(id));

        if (dto.getNombres() != null) {
            usuario.setNombres(dto.getNombres());
        }
        if (dto.getApellidos() != null) {
            usuario.setApellidos(dto.getApellidos());
        }
        if (dto.getFechaNacimiento() != null) {
            usuario.setFechaNacimiento(dto.getFechaNacimiento());
        }
        if (dto.getGenero() != null) {
            usuario.setGenero(dto.getGenero());
        }
        if (dto.getStatus() != null) {
            usuario.setStatus(dto.getStatus());
        }
        if (dto.getEmail() != null) {
            usuario.setEmail(dto.getEmail());
        }

        Usuario actualizado = usuarioRepository.save(usuario);
        return usuarioMapper.toResponseDTO(actualizado);
    }
}

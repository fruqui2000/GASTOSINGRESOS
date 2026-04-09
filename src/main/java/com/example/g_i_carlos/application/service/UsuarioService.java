package com.example.g_i_carlos.application.service;

import com.example.g_i_carlos.domain.model.Rol;
import com.example.g_i_carlos.domain.model.Usuario;
import com.example.g_i_carlos.domain.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario login(String username, String password) {
        Usuario usuario = usuarioRepository.findByUsername(username);
        if (usuario != null && usuario.getPassword().equals(password)) {
            return usuario;
        }
        return null;
    }

    public boolean registrarUsuario(String username, String password, String rolString) {

        if (usuarioRepository.findByUsername(username) != null) {
            return false;
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setUsername(username);
        nuevoUsuario.setPassword(password);
        nuevoUsuario.setRol(Rol.valueOf(rolString.toUpperCase())); // Convierte el texto al Enum

        usuarioRepository.save(nuevoUsuario);
        return true;
    }
}
package com.example.g_i_carlos.domain.repository;

import com.example.g_i_carlos.domain.model.Usuario;

public interface UsuarioRepository {
    Usuario findByUsername(String username);
    void save(Usuario usuario); // Añadimos esta línea
}
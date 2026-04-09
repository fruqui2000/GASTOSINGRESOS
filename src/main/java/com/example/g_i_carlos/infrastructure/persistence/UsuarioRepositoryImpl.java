package com.example.g_i_carlos.infrastructure.persistence;

import com.example.g_i_carlos.domain.model.Usuario;
import com.example.g_i_carlos.domain.repository.UsuarioRepository;
import com.example.g_i_carlos.infrastructure.persistence.entity.UsuarioEntity;
import com.example.g_i_carlos.infrastructure.persistence.repository.JpaUsuarioRepository;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository {

    private final JpaUsuarioRepository jpaRepository;

    public UsuarioRepositoryImpl(JpaUsuarioRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Usuario findByUsername(String username) {
        UsuarioEntity entity = jpaRepository.findByUsername(username);
        return entity != null ? entity.toDomain() : null;
    }

    // Añadimos este bloque entero
    @Override
    public void save(Usuario usuario) {
        UsuarioEntity entity = new UsuarioEntity();
        entity.setUsername(usuario.getUsername());
        entity.setPassword(usuario.getPassword());
        entity.setRol(usuario.getRol());
        jpaRepository.save(entity);
    }
}
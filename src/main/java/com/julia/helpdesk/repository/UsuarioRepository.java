package com.julia.helpdesk.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.julia.helpdesk.model.Usuario;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    Optional<Usuario> findByNomeUsuario(String nomeUsuario);

    boolean existsByNomeUsuario(String nomeUsuario);
}

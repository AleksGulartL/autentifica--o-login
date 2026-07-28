package com.example.autentificacao_login.repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.autentificacao_login.entidades.user.Usuario;

public interface Repositorio_usuario extends JpaRepository<Usuario, String> {

    Optional<Usuario> findByEmail(String login);
    
}

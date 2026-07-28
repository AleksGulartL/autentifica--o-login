package com.example.autentificacao_login.infra.security;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.autentificacao_login.entidades.user.Usuario;
import com.example.autentificacao_login.repositorios.Repositorio_usuario;

@Service
public class DetalhesDoUsuario implements UserDetailsService {
    
    @Autowired
    Repositorio_usuario repositorio_usuario; // injeta o repositorio_usuario

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = this.repositorio_usuario.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("Usuario nao encontrado")); 
        return new org.springframework.security.core.userdetails.User(usuario.getLogin(), usuario.getPassword(), Collections.emptyList());
    }
}

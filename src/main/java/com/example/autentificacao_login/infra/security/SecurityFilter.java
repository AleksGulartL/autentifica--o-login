package com.example.autentificacao_login.infra.security;

import org.springframework.web.filter.OncePerRequestFilter;

import com.example.autentificacao_login.entidades.user.Usuario;
import com.example.autentificacao_login.repositorios.Repositorio_usuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;
import java.util.Optional;

@Component
public class SecurityFilter extends OncePerRequestFilter{

    @Autowired // faz com que a variavel seja inicializada automaticamente
    TokenService tokenService; // injeta o TokenService

    @Autowired
    Repositorio_usuario repositorio_usuario; // injeta o repositorio_usuario

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException { // esse metodo vai ser executado antes de cada requisicao
        var token = this.recoverToken(request); // recupera o token
        var login = this.tokenService.validarToken(token); // valida o token
        
        if (login != null){ 
            Optional<Usuario> usuario = repositorio_usuario.findByEmail(login); //.orElseThrow(() -> new RuntimeException("Usuario nao encontrado")); // busca o usuario no banco de dados
            var authorities = Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")); // cria uma lista de autoridades
            var authentication = new UsernamePasswordAuthenticationToken(usuario, null, authorities); // cria o token
            SecurityContextHolder.getContext().setAuthentication(authentication); // define o token no contexto de seguranca
        }
    }

    private String recoverToken(HttpServletRequest request){ // metodo para recuperar o token
        var authHeader = request.getHeader("Authorization"); // recupera o header de autorizacao
        if(authHeader == null) return null; // se o header for nulo, retorna null
        return authHeader.replace("Bearer ", ""); // remove o prefixo "Bearer " do header
    }
}

 
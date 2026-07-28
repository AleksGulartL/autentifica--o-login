package com.example.autentificacao_login.infra.security;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.example.autentificacao_login.entidades.user.Usuario;

@Service

public class TokenService {

    @Value("${api.security.token.secret}") // insere o valor da chave secreta definida no application.properties
    private String secret; // chave secreta definida no application.properties

    public String gerarToken(Usuario usuario){
        try {
          Algorithm algoritmo = Algorithm.HMAC256(secret); // define o algoritmo de criptografia HMAC256
          String token = JWT.create()
            .withIssuer("repositorio_usuario") // define o emissor do token
            .withSubject(usuario.getEmail()) // define o emissor do token
            .withExpiresAt(dataExpiracao()) // define o tempo de expiração do token
            .sign(algoritmo); // define o algoritmo de criptografia
          return token;

        } catch (JWTVerificationException e) {
            throw new RuntimeException("Erro enquanto estava autenticando");
        }
        
    }

    private Instant dataExpiracao(){
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("UTC-3"));
        
    }

    public String validarToken(String token){
        try{
           Algorithm algoritmo = Algorithm.HMAC256(secret); 
           return JWT.require(algoritmo) // verifica o token
            .withIssuer("repositorio_usuario")
            .build() // cria o token
            .verify(token) // verifica o token
            .getSubject(); // pega o subject do token
        }
        catch(JWTVerificationException e) {
            return null;
        }
    }
    
        
    
}

package com.example.autentificacao_login.entidades.user;

import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import java.util.Optional;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity // define que a classe é uma entidade JPA
@Table(name = "usuarios") // define o nome da tabela no banco de dados
@Getter
@Setter
@AllArgsConstructor // cria um construtor com todos os parâmetros
@NoArgsConstructor // cria um construtor sem parâmetros
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // gera um UUID automático para o id    
    private String id;
    private String login;
    private String email;   
    private String password;
    
    public Optional<Usuario> orElseThrow(Object object) {
        throw new UnsupportedOperationException("Unimplemented method 'orElseThrow'");
    }

    public void setName(String name) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setName'");
    }

}


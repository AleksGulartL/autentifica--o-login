package com.example.autentificacao_login.controles;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("user")
public class UserController {
    @GetMapping
    public ResponseEntity<String> GetUser(){
        return ResponseEntity.ok("Usuario logado");

    }
    
}

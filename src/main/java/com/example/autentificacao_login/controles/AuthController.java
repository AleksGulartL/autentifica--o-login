package com.example.autentificacao_login.controles;

import org.apache.el.stream.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.autentificacao_login.dto.LoginRequestDTO;
import com.example.autentificacao_login.dto.RegisterRequestDTO;
import com.example.autentificacao_login.dto.ResponseDTO;
import com.example.autentificacao_login.entidades.user.Usuario;
import com.example.autentificacao_login.infra.security.TokenService;
import com.example.autentificacao_login.repositorios.Repositorio_usuario;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {

    private final Repositorio_usuario repositorio_usuario;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;
    
    @PostMapping("/login") // método POST para login
    public ResponseEntity login(@RequestBody LoginRequestDTO body){ // Recebe os dados de autenticação
        Usuario usuario = this.repositorio_usuario.findByEmail(body.Email()).orElseThrow(() -> new UsernameNotFoundException("Usuario nao encontrado")); 
        if (passwordEncoder.matches(usuario.getPassword(), body.Password())) { // Compara as senhas
            String token = tokenService.gerarToken(usuario); // Gera o token
            return ResponseEntity.ok(new ResponseDTO(usuario.getLogin(), token)); // Retorna o token
        } 
        return ResponseEntity.badRequest().build(); // Retorna erro 
    }

    public ResponseEntity registerUsuario(@RequestBody RegisterRequestDTO body){
        java.util.Optional<Usuario> usuario = this.repositorio_usuario.findByEmail(body.Email());
        if (usuario.isEmpty()) { // Verifica se o usuario nao existe
            Usuario novo_usuario = new Usuario();
            novo_usuario.setPassword(passwordEncoder.encode(body.Password())); // Codifica a senha
            novo_usuario.setEmail(body.Email());
            novo_usuario.setName(body.Name());
            this.repositorio_usuario.save(novo_usuario);

            String token = tokenService.gerarToken(novo_usuario);
            return ResponseEntity.ok(new ResponseDTO(novo_usuario.getLogin(), token)); // Retorna o token

        }
        return ResponseEntity.badRequest().build(); // Retorna erro
        

        
    }
}


 
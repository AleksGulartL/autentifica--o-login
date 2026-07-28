package com.example.autentificacao_login.infra.cors;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
// faz a liberação de requisições para que o front end possa acessar o back end
@Configuration
public class CorsConf implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) { // adiciona configurações de CORS
        registry.addMapping("/**") // mapeia todos os endpoint
                .allowedOrigins("http://localhost:4200") // permite todas as origens
                .allowedMethods("GET", "POST", "PUT", "DELETE"); // permite todos os métodos

    }

}

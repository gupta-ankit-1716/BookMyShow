package com.redx.BookMyShow.config;


import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
public class CorsConfig {

    public void addCorsMapping(CorsRegistry registry){
        registry.addMapping("/api/**").allowedOriginPatterns("http" +
                "://localhost:*","http://127.0.0.1:*").allowedMethods("GET",
                "POST","OPTIONS").allowedHeaders("*");
    }
}

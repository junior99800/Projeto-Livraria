package com.bookloop.bookloop_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class AuthorizationServerConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Desabilita o CSRF (necessário para o H2 Console funcionar)
                .csrf(csrf -> csrf.disable())

                // 2. Permite que o H2 Console abra dentro de um 'frame' (iframe)
                .headers(headers -> headers.frameOptions(frame -> frame.disable()))

                // 3. Regras de autorização
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/h2-console/**").permitAll()
                        .requestMatchers("/books/**").permitAll() // Libera a rota do H2
                        .anyRequest().authenticated() // O resto precisa de login
                )
                // 4. Habilita o formulário de login padrão (aquele que você caiu)
                .formLogin(form -> form.permitAll())
                .httpBasic(basic -> {});

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
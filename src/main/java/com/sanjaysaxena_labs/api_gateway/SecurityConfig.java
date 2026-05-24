package com.sanjaysaxena_labs.api_gateway;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        http
                // Disable CSRF as tokens are stored on the client side (Angular)
                .csrf(ServerHttpSecurity.CsrfSpec::disable)

                .authorizeExchange(exchanges -> exchanges
                        // Allow anyone to access health and metrics endpoints (Prometheus)
                        .pathMatchers("/actuator/**").permitAll()
                        // All business logic routes via the gateway must be securely authenticated
                        .anyExchange().authenticated()
                )

                // Configure the gateway strictly as an OAuth2 Resource Server validating JWTs
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(org.springframework.security.config.Customizer.withDefaults())
                );

        return http.build();
    }
    
}

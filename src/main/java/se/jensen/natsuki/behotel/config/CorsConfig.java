package se.jensen.natsuki.behotel.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain() throws Exception {
        http.csrf()

    }
}

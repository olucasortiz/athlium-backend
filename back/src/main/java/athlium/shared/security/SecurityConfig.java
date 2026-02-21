package athlium.shared.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                // Substitui (csrf -> csrf.disable()) por Method Reference
                .csrf(AbstractHttpConfigurer::disable)

                // Mantém o permitAll para todos os requests (bom para dev inicial)
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                )

                // Se for usar Basic Auth, o Customizer.withDefaults() é o padrão
                .httpBasic(Customizer.withDefaults())
                .build();
    }
}
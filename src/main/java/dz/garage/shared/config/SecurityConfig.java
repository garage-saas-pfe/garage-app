package dz.garage.shared.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // Socle : seules l'accueil et les ressources statiques sont publiques.
    // La connexion sera ajoutée dans l'issue #12.
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/accueil/**", "/css/**", "/webjars/**", "/error").permitAll()
                .anyRequest().authenticated());
        return http.build();
    }
}

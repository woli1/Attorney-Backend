package KSOURI_E.Attorney.configuration;

import jakarta.ws.rs.HttpMethod;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

@Configuration
@EnableWebSecurity

public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        var jwtAuthConverter =new JwtAuthenticationConverter();
        jwtAuthConverter.setJwtGrantedAuthoritiesConverter(new KeycloakRealmRoleConverter());
        http

                .csrf(csrf->csrf.disable())

                // CORS (optional, needed if frontend is separate)
                /*.cors(corsCustomizer -> corsCustomizer.configurationSource(request -> {
                    var configuration = new org.springframework.web.cors.CorsConfiguration();
                    configuration.setAllowedOrigins(List.of("*")); // adjust for production
                    configuration.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));
                    configuration.setAllowedHeaders(List.of("*"));
                    return configuration;
                }))*/


                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/customers/create").permitAll()  // Open for admin-client calls
                        .anyRequest().authenticated()                          // All other endpoints require JWT
                )

                // JWT filter (still enabled, will validate other endpoints)
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> {}));

        return http.build();
    }


}


package com.rkfabricator.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .cors(Customizer.withDefaults())

            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth

                // Admin Login
                .requestMatchers("/api/admin/login").permitAll()
                .requestMatchers("/api/admin/check-session").permitAll()

                // Public Projects API - Only GET
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/admin/projects",
                    "/api/admin/projects/**"
                ).permitAll()

                // Other Public Website APIs
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/projects/**"
                ).permitAll()

                // Public Feedback Submission
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/admin/feedback/submit"
                ).permitAll()

                // Approved Feedback
             // Approved Feedback - Public Access
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/admin/feedback/approved"
                ).permitAll()

                // Public Project Images
                .requestMatchers("/uploads/**").permitAll()

                // All Other Admin APIs Require Login
                .requestMatchers("/api/admin/**").authenticated()

                .anyRequest().permitAll()
            )

            .securityContext(context -> context
            	    .securityContextRepository(securityContextRepository())
            	)
            

            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable());

        return http.build();
    }

    // CORS Configuration
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(List.of(
            "http://localhost:5173",
            "http://localhost:5174",
            "https://rk-user-frontend-production.up.railway.app",
            "https://rk-admin-frontend-production.up.railway.app"
        ));

        config.setAllowedMethods(List.of(
            "GET",
            "POST",
            "PUT",
            "DELETE",
            "OPTIONS"
        ));

        config.setAllowedHeaders(List.of("*"));

        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
            new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", config);

        return source;
    }

    // Session Security Context Repository
    @Bean
    public SecurityContextRepository securityContextRepository() {

        return new HttpSessionSecurityContextRepository();
    }
}


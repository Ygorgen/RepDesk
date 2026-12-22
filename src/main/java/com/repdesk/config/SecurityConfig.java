package com.repdesk.config;

import com.repdesk.service.TenantUserDetailsService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.core.convert.converter.Converter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableWebSecurity
@ConditionalOnProperty(
        name = "app.admin-provisioning.enabled",
        havingValue = "false",
        matchIfMissing = true
)
public class SecurityConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource(
            @Value("${app.cors.allowed-origin-patterns}") String allowedOriginPatterns
    ) {
        List<String> originPatterns = Arrays.stream(allowedOriginPatterns.split(","))
                .map(String::trim)
                .filter(pattern -> !pattern.isEmpty())
                .toList();
        if (originPatterns.isEmpty()) {
            throw new IllegalStateException("Configure ao menos uma origem permitida em app.cors.allowed-origin-patterns.");
        }

        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOriginPatterns(originPatterns);
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of(
                "Authorization",
                "Content-Type",
                "X-Tenant-ID"
        ));
        configuration.setAllowCredentials(false);
        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", configuration);
        return source;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            Converter<Jwt, ? extends AbstractAuthenticationToken> jwtAuthenticationConverter
    ) throws Exception {
        http
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers(
                                "/api/v1/auth/login",
                                "/api/v1/public/**",
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html"
                        ).permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/auth/me").authenticated()
                        .requestMatchers("/api/v1/users/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/internal-services/financial-summary/month")
                        .hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/internal-services/financial-summary/date")
                        .hasAnyRole("ADMIN", "ATTENDANT")
                        .requestMatchers(HttpMethod.GET, "/api/v1/service-orders/**")
                        .hasAnyRole("ADMIN", "ATTENDANT", "TECHNICIAN")
                        .requestMatchers(HttpMethod.PATCH, "/api/v1/service-orders/*/status")
                        .hasAnyRole("ADMIN", "ATTENDANT", "TECHNICIAN")
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/v1/service-orders/**",
                                "/api/v1/internal-services/**"
                        ).hasAnyRole("ADMIN", "ATTENDANT")
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/v1/service-orders/**",
                                "/api/v1/internal-services/**"
                        ).hasAnyRole("ADMIN", "ATTENDANT")
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/v1/service-orders/**",
                                "/api/v1/internal-services/**"
                        ).hasAnyRole("ADMIN", "ATTENDANT")
                        .requestMatchers(HttpMethod.GET, "/api/v1/internal-services/**")
                        .hasAnyRole("ADMIN", "ATTENDANT")
                        .anyRequest().authenticated()
                )
                .exceptionHandling(exceptions -> exceptions
                        .authenticationEntryPoint((request, response, exception) -> {
                            response.setStatus(401);
                            response.setContentType("application/json");
                            response.setCharacterEncoding("UTF-8");
                            response.getWriter().write("{\"error\":\"Autenticação necessária.\"}");
                        })
                        .accessDeniedHandler((request, response, exception) -> {
                            response.setStatus(403);
                            response.setContentType("application/json");
                            response.setCharacterEncoding("UTF-8");
                            response.getWriter().write("{\"error\":\"Acesso não autorizado para este perfil.\"}");
                        })
                )
                .oauth2ResourceServer(resourceServer -> resourceServer
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter))
                );
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            TenantUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder
    ) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(provider);
    }

    @Bean
    public Converter<Jwt, ? extends AbstractAuthenticationToken> jwtAuthenticationConverter(
            TenantUserDetailsService userDetailsService
    ) {
        return jwt -> {
            UserDetails user = userDetailsService.loadUserByUsername(jwt.getSubject());
            if (!user.isEnabled()) {
                throw new InvalidBearerTokenException("A conta deste token está desativada.");
            }
            return new UsernamePasswordAuthenticationToken(user, jwt, user.getAuthorities());
        };
    }
}

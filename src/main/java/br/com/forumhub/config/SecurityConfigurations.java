package br.com.forumhub.config;



import br.com.forumhub.security.AutenticacaoFilter;
import br.com.forumhub.security.JWTAuthenticationFilter;
import br.com.forumhub.security.JWTTokenService;
import br.com.forumhub.security.JWTUtil;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfigurations {

    private final JWTTokenService tokenService;
    private final JWTAuthenticationFilter authenticationFilter;

    public SecurityConfigurations(JWTTokenService tokenService, JWTAuthenticationFilter authenticationFilter) {
        this.tokenService = tokenService;
        this.authenticationFilter = authenticationFilter;
    }

    // Bean do AuthenticationManager para injeção nos controllers
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // Bean para criptografia de senhas
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Configuração de segurança da API
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/h2-console/**").permitAll() // URLs públicas
                        .anyRequest().authenticated() // Demais URLs precisam de autenticação
                )
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin())) // Para usar H2 console
                .addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class); // JWT filter

        return http.build();
    }
}

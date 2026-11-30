package com.ollo.api.security;

import java.util.Base64;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
/**
 * Configuración de seguridad de la API.
 *
 * Define la cadena de filtros, el cifrado de contraseñas (BCrypt), el emisor y
 * el verificador de tokens JWT (firmados con HMAC-SHA256), el gestor de
 * autenticación y las reglas de acceso por rol a cada endpoint.
 */
@Configuration
public class SecurityConfig {

    private final SecretKey secretKey;
    /**
     * Construye la clave secreta a partir del secreto configurado.
     *
     * @param jwtSecret secreto en Base64 con el que se firman y verifican los tokens JWT.
     */
    public SecurityConfig(@Value("${ollo.jwt.secret}") String jwtSecret) {
        byte[] keyBytes = Base64.getDecoder().decode(jwtSecret.trim());
        this.secretKey = new SecretKeySpec(keyBytes, "HmacSHA256");
    }
    /**
     * Codificador de contraseñas con BCrypt, para cifrarlas y compararlas.
     *
     * @return el codificador de contraseñas.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    /**
     * Emisor de tokens JWT firmados con la clave secreta.
     *
     * @return el emisor de tokens.
     */
    @Bean 
    public JwtEncoder jwtEncoder(){
        return NimbusJwtEncoder.withSecretKey(secretKey).build();
    }
    /**
     * Verificador de tokens JWT con la clave secreta.
     *
     * @return el verificador de tokens.
     */
    @Bean 
    public JwtDecoder jwtDecoder(){
        return NimbusJwtDecoder.withSecretKey(secretKey).build();
    }
    /**
     * Gestor de autenticación que valida usuario y contraseña contra la base de datos.
     *
     * @param userDetailsService servicio que carga los usuarios.
     * @param passwordEncoder    codificador para comparar la contraseña.
     * @return el gestor de autenticación.
     */
    @Bean 
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder){
       DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(userDetailsService);
       authenticationProvider.setPasswordEncoder(passwordEncoder);
       
        return  new ProviderManager(authenticationProvider);
    }
    /**
     * Define la cadena de filtros de seguridad: API sin estado (JWT), sin CSRF,
     * las reglas de acceso por rol a cada endpoint y el manejador del 403.
     *
     * @param http                   configuración de seguridad web.
     * @param apiAccessDeniedHandler manejador que da formato a las respuestas 403.
     * @return la cadena de filtros de seguridad.
     * @throws Exception si falla la construcción de la cadena.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,ApiAccessDeniedHandler apiAccessDeniedHandler) throws Exception {
        http.csrf(csrf -> csrf.disable());
        http.sessionManagement(config -> config.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/login").permitAll()
                .requestMatchers("/api/auth/**").authenticated()
                .requestMatchers("/api/demo/scenario/*").hasRole("ADMIN")
                .requestMatchers("/api/users/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST,"/api/readings").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET,"/api/events").hasAnyRole("ADMIN","SUPERVISOR")
                .requestMatchers(HttpMethod.PUT,"/api/sensors/*/limits").hasAnyRole("ADMIN","SUPERVISOR")
                .requestMatchers("/api/**").authenticated()
                .requestMatchers("/error").permitAll()
                .anyRequest().authenticated());

        http.oauth2ResourceServer(
                oauth2 -> oauth2.accessDeniedHandler(apiAccessDeniedHandler).jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())));
        return http.build();
    }
    /**
     * Convierte los roles del token en autoridades de Spring Security.
     *
     * Lee el claim {@code roles} del token y lo usa tal cual, sin el prefijo
     * {@code SCOPE_} por defecto (el token ya trae {@code ROLE_}).
     *
     * @return el conversor de autenticación del token.
     */
    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter(){

        JwtGrantedAuthoritiesConverter jwtGrantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();
        jwtGrantedAuthoritiesConverter.setAuthoritiesClaimName("roles");
        jwtGrantedAuthoritiesConverter.setAuthorityPrefix("");

        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(jwtGrantedAuthoritiesConverter);


        return  jwtAuthenticationConverter;

    }

}

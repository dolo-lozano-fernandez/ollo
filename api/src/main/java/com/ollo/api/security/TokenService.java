package com.ollo.api.security;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
/**
 * Genera los tokens JWT de acceso de la API.
 */
@Service
public class TokenService {

    private final JwtEncoder jwtEncoder;
    private final long expirationHours;

    public TokenService(JwtEncoder jwtEncoder, @Value("${ollo.jwt.expiration-hours}") long expirationHours) {
        this.jwtEncoder = jwtEncoder;
        this.expirationHours = expirationHours;
    }

    /**
     * Genera un token JWT para un usuario ya autenticado.
     *
     * El token incluye el emisor, el usuario (subject), las fechas de emisión y
     * caducidad, y sus roles en el claim {@code roles} (solo las autoridades que
     * empiezan por {@code ROLE_}). Firmado con HMAC-SHA256.
     *
     * @param authentication usuario autenticado del que se genera el token.
     * @return el token JWT firmado, listo para enviar al cliente.
     */
    public String generateToken(Authentication authentication) {
        Instant now = Instant.now();
        Instant expiresAt = now.plus(expirationHours, ChronoUnit.HOURS);

        List<String> roles = authentication.getAuthorities()
                .stream()
                .map(authority -> authority.getAuthority())
                .filter((aut)->aut.startsWith("ROLE_"))
                .toList();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("ollo-api")
                .subject(authentication.getName())
                .issuedAt(now)
                .expiresAt(expiresAt)
                .claim("roles", roles)
                .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        return jwtEncoder.encode(JwtEncoderParameters.from(header,claims)).getTokenValue();
    }
}

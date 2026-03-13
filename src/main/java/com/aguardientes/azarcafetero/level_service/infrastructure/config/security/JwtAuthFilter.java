package com.aguardientes.azarcafetero.level_service.infrastructure.config.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * Se ejecuta en CADA request antes de llegar al controller.
 *
 * Flujo:
 *  1. Extrae el token del header "Authorization: Bearer xxx"
 *  2. Valida el JWT
 *  3. Extrae userId y rol
 *  4. Construye el contexto de seguridad de Spring
 *
 * Si el token no existe o es inválido, Spring Security
 * bloqueará el acceso en los endpoints que lo requieran.
 */
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;

    public JwtAuthFilter(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String token = extraerToken(request);

        if (token != null && jwtUtils.esValido(token)) {
            String userId = jwtUtils.extraerUserId(token);
            String rol    = jwtUtils.extraerRol(token);   // "ADMIN" o "JUGADOR"

            System.out.println(">>> userId extraído: " + userId);
            System.out.println(">>> rol extraído: " + rol);

            var authorities = List.of(new SimpleGrantedAuthority("ROLE_" + rol.toUpperCase()));
            var auth = new UsernamePasswordAuthenticationToken(userId, null, authorities);
            SecurityContextHolder.getContext().setAuthentication(auth);
        }

        filterChain.doFilter(request, response);
    }

    private String extraerToken(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (StringUtils.hasText(header) && header.startsWith("Bearer ")) {
            return header.substring(7);
        }
        return null;
    }
}

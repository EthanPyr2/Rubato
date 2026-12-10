package com.ethan.rubato.auth.security;

import com.ethan.rubato.auth.service.JwtService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException; // CORRIGÉ : l'IOException de Java, pas celle de io.jsonwebtoken

// Pas de @Component : le filtre est créé dans SecurityConfig (sinon Spring l'enregistrerait deux fois)
@RequiredArgsConstructor
public class JwtAuthentificationFilter extends OncePerRequestFilter { // CORRIGÉ : il faut hériter d'OncePerRequestFilter

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        // CORRIGÉ : « == » en Java (pas « === » comme en JavaScript),
        // et on vérifie que l'en-tête COMMENCE par "Bearer "
        if (header == null || !header.startsWith("Bearer ")) {
            filterChain.doFilter(request, response); // pas de jeton : on laisse passer, la requête reste anonyme
            return;
        }

        String token = header.substring(7); // on enlève « Bearer » et l'espace (7 caractères)

        try {
            String email = jwtService.extractEmail(token);

            // CORRIGÉ : on GARDE le résultat de loadUserByUsername dans une variable de type UserDetails
            UserDetails userDetails = userDetailsService.loadUserByUsername(email);

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

            // AJOUTÉ (TODO 4) : on range l'utilisateur dans le SecurityContext
            SecurityContextHolder.getContext().setAuthentication(authentication);

        } catch (JwtException | UsernameNotFoundException e) {
            // Jeton falsifié ou expiré, ou utilisateur supprimé :
            // on ne remplit pas le SecurityContext, donc la requête reste anonyme.
        }

        filterChain.doFilter(request, response); // dans TOUS les cas, on passe au filtre suivant
    }
}

package com.example.demo.security.jwt;

import com.example.demo.entities.User;
import com.example.demo.security.SecurityUser;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest req,
                                    HttpServletResponse res,
                                    FilterChain chain)
            throws ServletException, IOException{
        System.out.println("JWT FILTER RUNNING");
        String token = extract(req);
        System.out.println("TOKEN = " + token);

        if(token != null){
            try {
                Claims claims = jwtService.parse(token);
                System.out.println("CLAIMS = " + claims);
                User user = new User();
                user.setId(UUID.fromString(claims.getSubject()));
                user.setEmail(claims.get("email", String.class));
                user.setName(claims.get("username", String.class));

                SecurityUser principal = new SecurityUser(user);
                System.out.println("AUTH = " + principal);

                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(principal, null, principal.getAuthorities());

                SecurityContextHolder.getContext().setAuthentication(auth);
                System.out.println("SECURITY CONTEXT SET");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        chain.doFilter(req, res);
    }

    private String extract(HttpServletRequest request) {
        if (request.getCookies() == null) return null;
        return Arrays.stream(request.getCookies())
                .filter(c -> c.getName().equals("token"))
                .map(Cookie::getValue)
                .findFirst()
                .orElse(null);
    }
}

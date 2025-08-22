package com.project.expenseapp.filter;

import com.project.expenseapp.token.JWTAuthenticationToken;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JWTValidationFilter extends OncePerRequestFilter {

    private AuthenticationManager authenticationManager;

    public JWTValidationFilter(AuthenticationManager authenticationManager){
         this.authenticationManager = authenticationManager;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {


         String token = extractJwtFromToken(request);
         if(token != null){
             JWTAuthenticationToken jwtAuthenticationToken = new JWTAuthenticationToken(token);
             Authentication authentication = authenticationManager.authenticate(jwtAuthenticationToken);
             if(authentication.isAuthenticated()) {
                 SecurityContextHolder.getContext().setAuthentication(
                         authentication
                 );
             }
         }
         filterChain.doFilter(request,response);
    }
    private String extractJwtFromToken(HttpServletRequest request){
         String bearertoken = request.getHeader("Authorization");
         if(bearertoken != null && bearertoken.startsWith("Bearer ")){
              String token = bearertoken.substring(7);
              return token;
         }
         return  null;
    }
}

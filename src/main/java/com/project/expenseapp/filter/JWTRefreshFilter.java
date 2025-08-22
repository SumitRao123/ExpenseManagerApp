package com.project.expenseapp.filter;

import com.project.expenseapp.token.JWTAuthenticationToken;
import com.project.expenseapp.utilities.JWTUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JWTRefreshFilter extends OncePerRequestFilter {

    private JWTUtil jwtUtil;
    private AuthenticationManager authenticationManager;

    public JWTRefreshFilter(JWTUtil jwtUtil,AuthenticationManager authenticationManager){
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
          if(!request.getServletPath().equals("/refresh-token")){
              filterChain.doFilter(request,response);
              return;
          }
          String refreshToken = extractJWTFromCookie(request);
          if(refreshToken == null){
              response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
              return;
          }
        JWTAuthenticationToken jwtAuthenticationToken = new JWTAuthenticationToken(refreshToken);
        Authentication authentication = authenticationManager.authenticate(jwtAuthenticationToken);
        if(authentication.isAuthenticated()){
            String newToken = jwtUtil.generateToken(authentication.getName(),15);
            response.setHeader("Authorization","Bearer " + newToken);
        }
    }
    public String extractJWTFromCookie(HttpServletRequest request){
        Cookie []cookies = request.getCookies();
        String refreshToken = null;
        for(Cookie cookie : cookies){
            if("refreshToken".equals(cookie.getName())){
                refreshToken = cookie.getValue();
            }
        }
        return refreshToken;

    }
}

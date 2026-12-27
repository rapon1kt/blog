package com.raponi.blog.infrastructure.config;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.raponi.blog.infrastructure.security.JWTAdapter;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTConfig extends OncePerRequestFilter {

  private final JWTAdapter jwtAdpter;

  public JWTConfig(JWTAdapter jwtAdapter) {
    this.jwtAdpter = jwtAdapter;
  }

  @Override
  protected void doFilterInternal(
      HttpServletRequest request,
      HttpServletResponse response,
      FilterChain filterChain) throws ServletException, IOException {

    String header = request.getHeader("Authorization");

    if (header != null && header.startsWith("Bearer ")) {
      try {
        String token = header.substring(7);
        String accountId = jwtAdpter.extractAccountId(token);
        var authority = new SimpleGrantedAuthority("ROLE_" + jwtAdpter.extractRole(token));
        var auth = new UsernamePasswordAuthenticationToken(accountId, null, List.of(authority));
        SecurityContextHolder.getContext().setAuthentication(auth);
      } catch (JwtException | IllegalArgumentException e) {
        SecurityContextHolder.clearContext();
      }
    }

    filterChain.doFilter(request, response);
  }

}

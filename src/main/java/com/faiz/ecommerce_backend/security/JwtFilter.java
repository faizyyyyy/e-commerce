package com.faiz.ecommerce_backend.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class    JwtFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String AuthHeader = request.getHeader("Authorization");

        if(AuthHeader==null||!AuthHeader.startsWith("Bearer ")){
            filterChain.doFilter(request,response);
            return;
        }
        String token = AuthHeader.substring(7);

        try {String email = jwtutil.extractUsername(token);

        UserDetails userDetails= userDetailsService.loadUserByUsername(email);


        if(jwtutil.validateToken(token,userDetails)) {
            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

            SecurityContextHolder.getContext().setAuthentication(authToken);
        }
        } catch (Exception e) {
            filterChain.doFilter(request,response);
            return;
        }
        filterChain.doFilter(request,response);

    }
    private final JwtUtil jwtutil;
    private final UserDetailsServiceImpl userDetailsService;

    public JwtFilter(JwtUtil jwtUtil,UserDetailsServiceImpl userDetailsService){
        this.jwtutil=jwtUtil;
        this.userDetailsService=userDetailsService;
    }
}

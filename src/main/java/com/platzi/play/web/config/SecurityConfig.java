/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.platzi.play.web.config;

public class SecurityConfig {
    
}
/*
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Value("${security.api-key:default-key-123}")
    private String validApiKey;
    
    @Value("${security.allowed-ips:127.0.0.1,192.168.,10.0.}")
    private String allowedIps;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html")
                .authenticated()
                .anyRequest().permitAll()
            )
            .addFilterBefore(new ApiKeyIpFilter(), BasicAuthenticationFilter.class)
            .csrf(csrf -> csrf.disable());
        
        return http.build();
    }
    
    public class ApiKeyIpFilter implements Filter {
        private final Set<String> allowedPrefixes = new HashSet<>();
        
        @Override
        public void init(FilterConfig filterConfig) {
            // Inicializar la lista de IPs permitidas
            allowedPrefixes.addAll(Arrays.asList(allowedIps.split(",")));
        }
        
        @Override
        public void doFilter(ServletRequest request, ServletResponse response, 
                           FilterChain chain) throws IOException, ServletException {
            
            HttpServletRequest httpRequest = (HttpServletRequest) request;
            HttpServletResponse httpResponse = (HttpServletResponse) response;
            
            // Verificar si es una ruta de Swagger
            String path = httpRequest.getRequestURI();
            boolean isSwaggerPath = path.contains("/swagger-ui") || 
                                   path.contains("/v3/api-docs") || 
                                   path.contains("/swagger-ui.html");
            
            if (isSwaggerPath) {
                // 1. Verificar API Key
                
                String apiKey = httpRequest.getHeader("X-API-KEY");
                if (!validApiKey.equals(apiKey)) {
                    sendUnauthorized(httpResponse, "API Key inválida o faltante");
                    return;
                }
                
                // 2. Verificar IP
                String clientIp = getClientIp(httpRequest);
                boolean ipAllowed = allowedPrefixes.stream()
                    .anyMatch(prefix -> 
                        prefix.equals("*") || 
                        prefix.equals(clientIp) || 
                        clientIp.startsWith(prefix)
                    );
                
                if (!ipAllowed) {
                    sendUnauthorized(httpResponse, "IP no autorizada: " + clientIp);
                    return;
                }
            }
            
            chain.doFilter(request, response);
        }
        
        private String getClientIp(HttpServletRequest request) {
            // Proxies reversos
            String ip = request.getHeader("X-Forwarded-For");
            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("X-Real-IP");
            }
            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getRemoteAddr();
            }
            
            // Tomar la primera IP si hay múltiples
            if (ip != null && ip.contains(",")) {
                ip = ip.split(",")[0].trim();
            }
            
            return ip != null ? ip : "0.0.0.0";
        }
        
        private void sendUnauthorized(HttpServletResponse response, String message) 
            throws IOException {
            response.setStatus(401);
            response.setContentType("application/json");
            response.getWriter().write(
                String.format("{\"error\": \"Unauthorized\", \"message\": \"%s\"}", message)
            );
        }
        
        @Override
        public void destroy() {
            // Limpiar recursos si es necesario
        }
    }
}
*/
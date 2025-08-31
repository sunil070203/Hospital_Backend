package com.hms.gateway.security;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;
@Component
public class JwtAuthFilter implements WebFilter {
  @Value("${auth.validate-url:http://localhost:9000/auth/validate}")
  String validateUrl; // In real-world, call auth-service; here we just pass through.
  @Override
  public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
    // For starter skeleton, only check presence of Bearer header for protected paths.
    String path = exchange.getRequest().getPath().toString();
    if (path.startsWith("/auth/") || path.startsWith("/actuator")) {
      return chain.filter(exchange);
    }
    String auth = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
    if (auth == null || !auth.startsWith("Bearer ")) {
      exchange.getResponse().setStatusCode(org.springframework.http.HttpStatus.UNAUTHORIZED);
      return exchange.getResponse().setComplete();
    }
    return chain.filter(exchange);
  }
}

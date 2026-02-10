package com.example.api_gateway.filter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Gateway filter factory for validating JWT tokens in incoming requests.
 * 
 * This factory creates a {@link GatewayFilter} that intercepts HTTP requests
 * and validates their JWT authentication tokens by delegating to an external
 * authentication service.
 * 
 * <p>The filter performs the following operations:
 * <ul>
 *   <li>Extracts the Bearer token from the request's Authorization header</li>
 *   <li>Returns HTTP 401 (UNAUTHORIZED) if the token is missing or invalid</li>
 *   <li>Validates the token by calling the authentication service's /validate endpoint</li>
 *   <li>Proceeds with the request chain if validation succeeds</li>
 * </ul>
 * 
 * <p>Configuration:
 * <ul>
 *   <li>{@code auth.service.url}: The base URL of the authentication service</li>
 * </ul>
 * 
 * @author
 * @version 1.0
 * @see AbstractGatewayFilterFactory
 * @see GatewayFilter
 */
@Component
public class JWTValidationGatewayFilterFactory extends AbstractGatewayFilterFactory<Object>{
    private final WebClient webClient;

    public JWTValidationGatewayFilterFactory(WebClient.Builder webClientBuilder, @Value("${AUTH_SERVICE_URL}") String authServiceUrl) {
        super(Object.class);
        this.webClient = webClientBuilder.baseUrl(authServiceUrl).build();
    }
    @Override
    public GatewayFilter apply(Object config) {
        return (exchange, chain) -> {
            String token = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
            if(token == null || !token.startsWith("Bearer ")) {
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }
            return webClient.get()
                .uri("/validate")
                .header(HttpHeaders.AUTHORIZATION, token)
                .retrieve()
                .toBodilessEntity()
                .then(chain.filter(exchange));
        };
    }
}

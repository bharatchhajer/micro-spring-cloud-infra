package com.js.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.cloud.gateway.route.RouteLocator;
@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}
	
    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("products", r -> r.path("/products/**")
                                     .uri("lb://PRODUCT-SERVICE"))
            .route("orders",   r -> r.path("/orders/**")
                                     .uri("lb://ORDER-SERVICE"))
            .route("accounts", r -> r.path("/accounts/**")
                                     .uri("lb://ACCOUNT-SERVICE"))
            .build();
    }

	/*
	@Bean
	public RouterFunction<ServerResponse> gatewayRoutes() {
	    return RouterFunctions.route()
	        // Product Service
	        .add(GatewayRouterFunctions.route("product-service")
	        	.route(GatewayRequestPredicates.path("/products/**"), HandlerFunctions.http())
	            .before( BeforeFilterFunctions.uri("http://localhost:8091") )
	            .build())

	        // Account Service
	        .add(GatewayRouterFunctions.route("account-service")
	            .route(GatewayRequestPredicates.path("/accounts/**"), HandlerFunctions.http())
		        .before( BeforeFilterFunctions.uri("http://localhost:8092") )
	            .build())
	        
	        // Order Service
	        .add(GatewayRouterFunctions.route("order-service")
	            .route(GatewayRequestPredicates.path("/orders/**"), HandlerFunctions.http())
	            .before( BeforeFilterFunctions.uri("http://localhost:8093") )
	            .build())

	        .build();
	} */

}




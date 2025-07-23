package com.medilabosolutions.gateway

import com.medilabosolutions.Gateway
import com.medilabosolutions.ServiceHostname
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.cloud.gateway.route.RouteLocator
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
@ConditionalOnProperty(Gateway.CONDITIONAL)
class RouteConfig {
    @Bean
    fun routesGateway(builder: RouteLocatorBuilder): RouteLocator =
        builder
            .routes()
            .route("auth") { it.path("/api/auth/**").uri("https://${ServiceHostname.AUTH}:8443") }
            .route("consultation") { it.path("/api/consultation/**").uri("https://${ServiceHostname.CONSULTATION}:8443") }
            .route("frontend") { it.path("/**").uri("https://${ServiceHostname.FRONTEND}:8443") }
            .route("symptom") { it.path("/api/symptom/**").uri("https://${ServiceHostname.SYMPTOM}:8443") }
            .route("user") { it.path("/api/user/**").uri("https://${ServiceHostname.USER}:8443") }
            .build()
}

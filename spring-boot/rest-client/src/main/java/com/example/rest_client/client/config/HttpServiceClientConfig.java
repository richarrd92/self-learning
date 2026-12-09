package com.example.rest_client.client.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

/**
 * 
 * HttpServiceClientConfig
 * This configuration class is responsible for importing the RestClientServiceV2 interface as an HTTP service client.
 * It uses the @ImportHttpServices annotation to register the RestClientServiceV2 interface, allowing Spring to generate a client implementation for it at runtime.
 *
 */
@Configuration
@ImportHttpServices({
    com.example.rest_client.client.service.RestClientServiceV2.class
}) 
public class HttpServiceClientConfig {}

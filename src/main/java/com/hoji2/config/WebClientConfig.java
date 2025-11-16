package com.hoji2.config;

import com.hoji2.config.properties.HttpClientProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.ConnectionProvider;

/**
 * WebClient 설정 (비동기 HTTP 클라이언트)
 */
@Configuration
@RequiredArgsConstructor
public class WebClientConfig {

    private final HttpClientProperties httpClientProperties;

    @Bean
    public WebClient webClient() {
        HttpClientProperties.WebClient properties = httpClientProperties.getWebClient();

        // Connection Pool 설정
        ConnectionProvider connectionProvider = ConnectionProvider.builder("custom")
                .maxConnections(properties.getMaxConnections())
                .maxIdleTime(properties.getMaxIdleTime())
                .maxLifeTime(properties.getMaxLifeTime())
                .pendingAcquireTimeout(properties.getPendingAcquireTimeout())
                .evictInBackground(properties.getEvictInBackground())
                .build();

        // HttpClient 설정
        HttpClient httpClient = HttpClient.create(connectionProvider)
                .responseTimeout(properties.getResponseTimeout());

        return WebClient.builder()
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .build();
    }
}

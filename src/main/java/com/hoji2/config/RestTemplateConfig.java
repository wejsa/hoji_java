package com.hoji2.config;

import com.hoji2.config.properties.HttpClientProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * RestTemplate 설정 (동기 HTTP 클라이언트)
 */
@Configuration
@RequiredArgsConstructor
public class RestTemplateConfig {

    private final HttpClientProperties httpClientProperties;

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        HttpClientProperties.RestTemplate properties = httpClientProperties.getRestTemplate();

        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(properties.getConnectTimeout());
        requestFactory.setReadTimeout(properties.getReadTimeout());

        return builder
                .setConnectTimeout(properties.getConnectTimeout())
                .setReadTimeout(properties.getReadTimeout())
                .requestFactory(() -> new BufferingClientHttpRequestFactory(requestFactory))
                .build();
    }
}

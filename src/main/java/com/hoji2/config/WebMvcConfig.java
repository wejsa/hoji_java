package com.hoji2.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hoji2.common.context.RequestContextInterceptor;
import com.hoji2.common.logging.LoggingInterceptor;
import com.hoji2.common.logging.RequestResponseCachingFilter;
import com.hoji2.common.metrics.MetricsInterceptor;
import com.hoji2.common.util.JsonUtils;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Spring MVC 설정
 * 인터셉터, 필터 등록
 */
@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {

    private final RequestContextInterceptor requestContextInterceptor;
    private final LoggingInterceptor loggingInterceptor;
    private final MetricsInterceptor metricsInterceptor;
    private final ObjectMapper objectMapper;

    /**
     * JsonUtils에 ObjectMapper 설정
     */
    @PostConstruct
    public void init() {
        JsonUtils.setObjectMapper(objectMapper);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 컨텍스트 인터셉터 (가장 먼저 실행)
        registry.addInterceptor(requestContextInterceptor)
                .order(1)
                .addPathPatterns("/**")
                .excludePathPatterns("/actuator/**", "/h2-console/**", "/swagger-ui/**", "/v3/api-docs/**");

        // 로깅 인터셉터
        registry.addInterceptor(loggingInterceptor)
                .order(2)
                .addPathPatterns("/**")
                .excludePathPatterns("/actuator/**", "/h2-console/**", "/swagger-ui/**", "/v3/api-docs/**");

        // 메트릭 인터셉터
        registry.addInterceptor(metricsInterceptor)
                .order(3)
                .addPathPatterns("/**")
                .excludePathPatterns("/actuator/**", "/h2-console/**", "/swagger-ui/**", "/v3/api-docs/**");
    }

    /**
     * 요청/응답 캐싱 필터 등록
     */
    @Bean
    public FilterRegistrationBean<RequestResponseCachingFilter> requestResponseCachingFilter(
            RequestResponseCachingFilter filter) {
        FilterRegistrationBean<RequestResponseCachingFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(filter);
        registration.addUrlPatterns("/*");
        registration.setOrder(1);
        return registration;
    }
}

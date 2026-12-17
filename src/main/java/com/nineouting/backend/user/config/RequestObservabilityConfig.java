package com.nineouting.backend.user.config;

import io.micrometer.common.KeyValue;
import io.micrometer.common.KeyValues;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.server.observation.DefaultServerRequestObservationConvention;
import org.springframework.http.server.observation.ServerRequestObservationContext;

/**
 * k6 스모크 요청을 지표에서 따로 볼 수 있게 traffic 태그를 붙인다.
 * 요청 로그는 nineouting-common(web-common)의 요청 로그 필터가 모든 서비스에 같은 방식으로 남긴다.
 */
@Configuration(proxyBeanMethods = false)
class RequestObservabilityConfig {

    private static final String SMOKE_AGENT = "nineouting-k6-smoke";

    @Bean
    DefaultServerRequestObservationConvention requestObservationConvention() {
        return new DefaultServerRequestObservationConvention() {
            @Override
            public KeyValues getLowCardinalityKeyValues(ServerRequestObservationContext context) {
                return super.getLowCardinalityKeyValues(context)
                        .and(KeyValue.of("traffic", traffic(context.getCarrier())));
            }
        };
    }

    private static String traffic(HttpServletRequest request) {
        if (request != null && "GET".equals(request.getMethod())
                && "/actuator/health".equals(request.getRequestURI())
                && SMOKE_AGENT.equals(request.getHeader("User-Agent"))) {
            return "k6_smoke";
        }
        return "regular";
    }
}

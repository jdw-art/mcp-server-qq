package com.jacob.mcp.qq.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * @Author: Jacob
 * @Description: RestTemplate 配置类
 * @Date: 2025/7/30 21:48
 * @Version: 1.0
 */
@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(10000);   // 连接超时时间： 10秒
        factory.setReadTimeout(10000);      // 读取超时时间：10秒
        return new RestTemplate(factory);
    }
}

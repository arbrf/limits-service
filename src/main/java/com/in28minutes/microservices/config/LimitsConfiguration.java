package com.in28minutes.microservices.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@ConfigurationProperties("limits-service")
@Data
@Configuration
public class LimitsConfiguration {

    private int minimum;
    private int maximum;
}

package com.msa.user.config;

import graphql.analysis.MaxQueryComplexityInstrumentation;
import graphql.analysis.MaxQueryDepthInstrumentation;
import graphql.execution.instrumentation.Instrumentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GraphQlSecurityConfig {

    @Bean
    public Instrumentation maxQueryDepthInstrumentation(
            @Value("${app.graphql.max-depth:5}") int maxDepth
    ) {
        return new MaxQueryDepthInstrumentation(maxDepth);
    }

    @Bean
    public Instrumentation maxQueryComplexityInstrumentation(
            @Value("${app.graphql.max-complexity:50}") int maxComplexity
    ) {
        return new MaxQueryComplexityInstrumentation(maxComplexity);
    }
}

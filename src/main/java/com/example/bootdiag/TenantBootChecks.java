package com.example.bootdiag;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class TenantBootChecks {

    @Bean
    CommandLineRunner checkTenant() {
        return args -> {
            // Intentionally simple: look for TENANT_ALPHA_URL in env to simulate a required setting
            String url = System.getenv("TENANT_ALPHA_URL");
            if (url == null || url.isBlank()) {
                throw new MissingTenantConfigException("alpha");
            }
        };
    }
}

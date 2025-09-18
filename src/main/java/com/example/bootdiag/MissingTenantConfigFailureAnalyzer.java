package com.example.bootdiag;

import org.springframework.boot.diagnostics.AbstractFailureAnalyzer;
import org.springframework.boot.diagnostics.FailureAnalysis;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;

@Order(Ordered.HIGHEST_PRECEDENCE)
public class MissingTenantConfigFailureAnalyzer
        extends AbstractFailureAnalyzer<MissingTenantConfigException> {

    @Override
    protected FailureAnalysis analyze(Throwable rootFailure, MissingTenantConfigException cause) {
        String description = "Your application failed to start because a required tenant " +
                "configuration was not found.\nTenant key: " + cause.getTenantKey();

        String action = String.join("\n",
                "• Set env var TENANT_" + cause.getTenantKey().toUpperCase() + "_URL",
                "• Or put it in application-*.yaml under your active profile",
                "• If using Vault/Config Server, ensure the key exists and is readable");

        return new FailureAnalysis(description, action, cause);
    }
}

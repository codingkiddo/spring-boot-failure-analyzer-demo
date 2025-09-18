package com.example.bootdiag;

public class MissingTenantConfigException extends RuntimeException {
    private final String tenantKey;

    public MissingTenantConfigException(String tenantKey) {
        super("Missing tenant configuration for: " + tenantKey);
        this.tenantKey = tenantKey;
    }

    public String getTenantKey() {
        return tenantKey;
    }
}

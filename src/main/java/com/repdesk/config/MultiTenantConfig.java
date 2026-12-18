package com.repdesk.config;

import com.zaxxer.hikari.HikariDataSource;
import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

import javax.sql.DataSource;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

@Configuration
public class MultiTenantConfig {

    private static final Pattern VALID_TENANT_PATTERN = Pattern.compile("^[a-z0-9_]{2,32}$");

    private final Map<Object, Object> targetDataSources = new ConcurrentHashMap<>();

    @Value("${app.multitenancy.db-host:localhost}")
    private String dbHost;

    @Value("${app.multitenancy.db-port:3306}")
    private int dbPort;

    @Value("${app.multitenancy.db-prefix:repdesk_}")
    private String dbPrefix;

    @Value("${app.multitenancy.db-username:root}")
    private String dbUsername;

    @Value("${app.multitenancy.db-password:}")
    private String dbPassword;

    @Value("${app.multitenancy.db-params:useTimezone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true}")
    private String dbParams;

    @Bean
    public DataSource dataSource() {
        AbstractRoutingDataSource routingDataSource = new AbstractRoutingDataSource() {
            @Override
            protected Object determineCurrentLookupKey() {
                String tenant = TenantContext.getTenant();

                if (tenant == null || tenant.isBlank() || "default".equals(tenant)) {
                    throw new IllegalStateException("Nenhuma loja identificada na requisicao.");
                }

                String normalizedTenant = tenant.trim().toLowerCase(Locale.ROOT);
                if (!VALID_TENANT_PATTERN.matcher(normalizedTenant).matches()) {
                    throw new IllegalArgumentException("Identificador de loja invalido: " + normalizedTenant);
                }

                if (!targetDataSources.containsKey(normalizedTenant)) {
                    synchronized (this) {
                        if (!targetDataSources.containsKey(normalizedTenant)) {
                            targetDataSources.put(normalizedTenant, createDataSourceForTenant(normalizedTenant));
                            setTargetDataSources(targetDataSources);
                            afterPropertiesSet();
                        }
                    }
                }
                return normalizedTenant;
            }
        };

        targetDataSources.put("placeholder", createInactivePlaceholder());
        routingDataSource.setTargetDataSources(targetDataSources);
        routingDataSource.setLenientFallback(false);
        return routingDataSource;
    }

    private DataSource createDataSourceForTenant(String tenantId) {
        String dbName = dbPrefix + tenantId;
        String jdbcUrl = String.format("jdbc:mysql://%s:%d/%s?%s", dbHost, dbPort, dbName, dbParams);

        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl(jdbcUrl);
        ds.setUsername(dbUsername);
        ds.setPassword(dbPassword);
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setMaximumPoolSize(3);
        ds.setMinimumIdle(0);
        ds.setIdleTimeout(60000);

        Flyway.configure()
                .dataSource(ds)
                .locations("classpath:db/migration")
                .load()
                .migrate();

        return ds;
    }

    private DataSource createInactivePlaceholder() {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl(String.format("jdbc:mysql://%s:%d/mysql?%s", dbHost, dbPort, dbParams));
        ds.setUsername(dbUsername);
        ds.setPassword(dbPassword);
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setMaximumPoolSize(1);
        ds.setMinimumIdle(0);
        return ds;
    }
}
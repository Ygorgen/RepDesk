package com.repdesk.config;

import com.zaxxer.hikari.HikariDataSource;
import org.flywaydb.core.Flyway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

import javax.sql.DataSource;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Configuration
public class MultiTenantConfig {

    private final Map<Object, Object> dataSources = new ConcurrentHashMap<>();

    @Bean
    public DataSource dataSource() {
        AbstractRoutingDataSource routingDataSource = new AbstractRoutingDataSource() {
            @Override
            protected Object determineCurrentLookupKey() {
                String tenant = TenantContext.getTenant();

                // Se acessar sem subdomínio (ex: apenas localhost:8080), barra na hora
                if (tenant == null || tenant.isBlank() || tenant.equals("default")) {
                    throw new IllegalStateException("Nenhuma loja identificada na requisição.");
                }

                // Se for o primeiro acesso dessa loja, conecta no banco dela e roda o Flyway
                if (!dataSources.containsKey(tenant)) {
                    synchronized (this) {
                        if (!dataSources.containsKey(tenant)) {
                            dataSources.put(tenant, createDataSourceForTenant(tenant));
                            super.afterPropertiesSet();
                        }
                    }
                }
                return tenant;
            }
        };

        // O Spring exige um mapa inicial não-vazio ao subir; usamos um placeholder inativo (0 conexões abertas)
        dataSources.put("placeholder", createInactivePlaceholder());

        routingDataSource.setTargetDataSources(dataSources);
        routingDataSource.setLenientFallback(false);
        return routingDataSource;
    }

    private DataSource createDataSourceForTenant(String tenantId) {
        String nomeBanco = "repdesk_" + tenantId;

        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl("jdbc:mysql://localhost:3306/" + nomeBanco + "?useTimezone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true");
        ds.setUsername("root");
        ds.setPassword("8363");
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");

        ds.setMaximumPoolSize(3);
        ds.setMinimumIdle(0);
        ds.setIdleTimeout(60000);

        // Roda o Flyway para criar/atualizar as tabelas dentro do banco da loja
        Flyway.configure()
                .dataSource(ds)
                .locations("classpath:db/migration")
                .load()
                .migrate();

        return ds;
    }

    private DataSource createInactivePlaceholder() {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl("jdbc:mysql://localhost:3306/mysql?useTimezone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true");
        ds.setUsername("root");
        ds.setPassword("8363");
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setMaximumPoolSize(1);
        ds.setMinimumIdle(0); // Não abre conexão nenhuma enquanto não for usado
        return ds;
    }
}
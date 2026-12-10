package com.repdesk.config;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teste-tenant")
public class TesteTenantController {

    private final JdbcTemplate jdbcTemplate;

    public TesteTenantController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping
    public String testar() {
        // Executa uma query simples no MySQL para forçar o roteamento e o Flyway
        String bancoAtual = jdbcTemplate.queryForObject("SELECT DATABASE()", String.class);
        return "Conectado com sucesso no banco: " + bancoAtual;
    }
}
package com.repdesk.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tenant_setup")
public class TenantSetup {

    @Id
    private Integer id;

    @Column(name = "bootstrap_completed", nullable = false)
    private boolean bootstrapCompleted;

    protected TenantSetup() {
    }

    public boolean isBootstrapCompleted() {
        return bootstrapCompleted;
    }

    public void setBootstrapCompleted(boolean bootstrapCompleted) {
        this.bootstrapCompleted = bootstrapCompleted;
    }
}

package com.repdesk.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "internal_services")
public class InternalService implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String deviceModel;

    @Column(nullable = false, length = 255)
    private String servicePerformed;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal cost;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amountCharged;

    @Column(nullable = false, unique = true, length = 30)
    private String protocol;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate createdAt;

    @Transient
    public BigDecimal getProfit() {
        if (cost == null || amountCharged == null) {
            return BigDecimal.ZERO;
        }

        return amountCharged.subtract(cost);
    }

    public InternalService() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDeviceModel() {
        return deviceModel;
    }

    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }

    public String getServicePerformed() {
        return servicePerformed;
    }

    public void setServicePerformed(String servicePerformed) {
        this.servicePerformed = servicePerformed;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public BigDecimal getAmountCharged() {
        return amountCharged;
    }

    public void setAmountCharged(BigDecimal amountCharged) {
        this.amountCharged = amountCharged;
    }

    public String getProtocol() {
        return protocol;
    }

    public void setProtocol(String protocol) {
        this.protocol = protocol;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof InternalService that)) return false;
        return Objects.equals(getId(), that.getId()) && Objects.equals(getDeviceModel(), that.getDeviceModel()) && Objects.equals(getServicePerformed(), that.getServicePerformed()) && Objects.equals(getCost(), that.getCost()) && Objects.equals(getAmountCharged(), that.getAmountCharged()) && Objects.equals(getProtocol(), that.getProtocol()) && Objects.equals(getCreatedAt(), that.getCreatedAt());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getDeviceModel(), getServicePerformed(), getCost(), getAmountCharged(), getProtocol(), getCreatedAt());
    }
}

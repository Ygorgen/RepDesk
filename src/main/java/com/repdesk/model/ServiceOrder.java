package com.repdesk.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.repdesk.enums.PaymentMethod;
import com.repdesk.enums.ServiceOrderStatus;
import jakarta.persistence.*;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "service_orders")
@EntityListeners(AuditingEntityListener.class)
public class ServiceOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String protocol;

    @Column(nullable = false, length = 100)
    private String clientName;

    @Column(length = 100)
    private String deviceModel;

    @Column(length = 100)
    private String contactNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private ServiceOrderStatus status;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String problem;

    private Boolean turnsOn;

    private Boolean screenWorking;

    private Boolean touchWorking;

    private Boolean chargingWorking;

    private Boolean physicalDamage;

    private boolean wetDevice;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private PaymentMethod paymentMethod;

    @Column(precision = 10, scale = 2)
    private BigDecimal paymentAmount;

    // Segunda forma de pagamento
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private PaymentMethod secondPaymentMethod;

    @Column(precision = 10, scale = 2)
    private BigDecimal secondPaymentAmount;

    private String observations;

    @Column(precision = 10, scale = 2)
    private BigDecimal budgetAmount;

    //Data de recebimento
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime deviceReceivedOn;

    @Column(length = 100)
    private String estimatedCompletionTime;

    //Data de entrega
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime deliveredAt;

    //Data da ultima atualização
    @LastModifiedDate
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime updatedAt;

    public ServiceOrder() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProtocol() {
        return protocol;
    }

    public void setProtocol(String protocol) {
        this.protocol = protocol;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getDeviceModel() {
        return deviceModel;
    }

    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public ServiceOrderStatus getStatus() {
        return status;
    }

    public void setStatus(ServiceOrderStatus status) {
        this.status = status;
    }

    public String getProblem() {
        return problem;
    }

    public void setProblem(String problem) {
        this.problem = problem;
    }

    public Boolean getTurnsOn() {
        return turnsOn;
    }

    public void setTurnsOn(Boolean turnsOn) {
        this.turnsOn = turnsOn;
    }

    public Boolean getScreenWorking() {
        return screenWorking;
    }

    public void setScreenWorking(Boolean screenWorking) {
        this.screenWorking = screenWorking;
    }

    public Boolean getTouchWorking() {
        return touchWorking;
    }

    public void setTouchWorking(Boolean touchWorking) {
        this.touchWorking = touchWorking;
    }

    public Boolean getChargingWorking() {
        return chargingWorking;
    }

    public void setChargingWorking(Boolean chargingWorking) {
        this.chargingWorking = chargingWorking;
    }

    public Boolean getPhysicalDamage() {
        return physicalDamage;
    }

    public void setPhysicalDamage(Boolean physicalDamage) {
        this.physicalDamage = physicalDamage;
    }

    public boolean isWetDevice() {
        return wetDevice;
    }

    public void setWetDevice(boolean wetDevice) {
        this.wetDevice = wetDevice;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public BigDecimal getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(BigDecimal paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public PaymentMethod getSecondPaymentMethod() {
        return secondPaymentMethod;
    }

    public void setSecondPaymentMethod(PaymentMethod secondPaymentMethod) {
        this.secondPaymentMethod = secondPaymentMethod;
    }

    public BigDecimal getSecondPaymentAmount() {
        return secondPaymentAmount;
    }

    public void setSecondPaymentAmount(BigDecimal secondPaymentAmount) {
        this.secondPaymentAmount = secondPaymentAmount;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public BigDecimal getBudgetAmount() {
        return budgetAmount;
    }

    public void setBudgetAmount(BigDecimal budgetAmount) {
        this.budgetAmount = budgetAmount;
    }

    public LocalDateTime getDeviceReceivedOn() {
        return deviceReceivedOn;
    }

    public void setDeviceReceivedOn(LocalDateTime deviceReceivedOn) {
        this.deviceReceivedOn = deviceReceivedOn;
    }

    public String getEstimatedCompletionTime() {
        return estimatedCompletionTime;
    }

    public void setEstimatedCompletionTime(String estimatedCompletionTime) {
        this.estimatedCompletionTime = estimatedCompletionTime;
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(LocalDateTime deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ServiceOrder that)) return false;
        return isWetDevice() == that.isWetDevice() && Objects.equals(getId(), that.getId()) && Objects.equals(getProtocol(), that.getProtocol()) && Objects.equals(getClientName(), that.getClientName()) && Objects.equals(getDeviceModel(), that.getDeviceModel()) && Objects.equals(getContactNumber(), that.getContactNumber()) && getStatus() == that.getStatus() && Objects.equals(getProblem(), that.getProblem()) && Objects.equals(getTurnsOn(), that.getTurnsOn()) && Objects.equals(getScreenWorking(), that.getScreenWorking()) && Objects.equals(getTouchWorking(), that.getTouchWorking()) && Objects.equals(getChargingWorking(), that.getChargingWorking()) && Objects.equals(getPhysicalDamage(), that.getPhysicalDamage()) && getPaymentMethod() == that.getPaymentMethod() && Objects.equals(getPaymentAmount(), that.getPaymentAmount()) && getSecondPaymentMethod() == that.getSecondPaymentMethod() && Objects.equals(getSecondPaymentAmount(), that.getSecondPaymentAmount()) && Objects.equals(getObservations(), that.getObservations()) && Objects.equals(getBudgetAmount(), that.getBudgetAmount()) && Objects.equals(getDeviceReceivedOn(), that.getDeviceReceivedOn()) && Objects.equals(getEstimatedCompletionTime(), that.getEstimatedCompletionTime()) && Objects.equals(getDeliveredAt(), that.getDeliveredAt()) && Objects.equals(getUpdatedAt(), that.getUpdatedAt());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getProtocol(), getClientName(), getDeviceModel(), getContactNumber(), getStatus(), getProblem(), getTurnsOn(), getScreenWorking(), getTouchWorking(), getChargingWorking(), getPhysicalDamage(), isWetDevice(), getPaymentMethod(), getPaymentAmount(), getSecondPaymentMethod(), getSecondPaymentAmount(), getObservations(), getBudgetAmount(), getDeviceReceivedOn(), getEstimatedCompletionTime(), getDeliveredAt(), getUpdatedAt());
    }
}
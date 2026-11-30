package com.repdesk.data.dto.v1;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.repdesk.enums.PaymentMethod;
import com.repdesk.enums.ServiceOrderStatus;
import jakarta.persistence.*;
import org.springframework.data.annotation.LastModifiedDate;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
@JsonPropertyOrder({"id","clientName","protocol","contactNumber","status","problem","budgetAmount","receivedAt","receivedAt"})
public class ServiceOrderDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String protocol;

    private String clientName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String contactNumber;

    private ServiceOrderStatus status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String problem;

    private Boolean turnsOn;

    private Boolean screenWorking;

    private Boolean touchWorking;

    private Boolean chargingWorking;

    private Boolean physicalDamage;

    private boolean wetDevice;

    private PaymentMethod paymentMethod;

    private String observations;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private BigDecimal budgetAmount;

    //Data de recebimento
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime receivedAt;

    //Data de entrega
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime deliveredAt;

    public ServiceOrderDTO() {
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

    public LocalDateTime getReceivedAt() {
        return receivedAt;
    }

    public void setReceivedAt(LocalDateTime receivedAt) {
        this.receivedAt = receivedAt;
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(LocalDateTime deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ServiceOrderDTO dto)) return false;
        return isWetDevice() == dto.isWetDevice() && Objects.equals(getId(), dto.getId()) && Objects.equals(getProtocol(), dto.getProtocol()) && Objects.equals(getClientName(), dto.getClientName()) && Objects.equals(getContactNumber(), dto.getContactNumber()) && getStatus() == dto.getStatus() && Objects.equals(getProblem(), dto.getProblem()) && Objects.equals(getTurnsOn(), dto.getTurnsOn()) && Objects.equals(getScreenWorking(), dto.getScreenWorking()) && Objects.equals(getTouchWorking(), dto.getTouchWorking()) && Objects.equals(getChargingWorking(), dto.getChargingWorking()) && Objects.equals(getPhysicalDamage(), dto.getPhysicalDamage()) && getPaymentMethod() == dto.getPaymentMethod() && Objects.equals(getObservations(), dto.getObservations()) && Objects.equals(getBudgetAmount(), dto.getBudgetAmount()) && Objects.equals(getReceivedAt(), dto.getReceivedAt()) && Objects.equals(getDeliveredAt(), dto.getDeliveredAt());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getProtocol(), getClientName(), getContactNumber(), getStatus(), getProblem(), getTurnsOn(), getScreenWorking(), getTouchWorking(), getChargingWorking(), getPhysicalDamage(), isWetDevice(), getPaymentMethod(), getObservations(), getBudgetAmount(), getReceivedAt(), getDeliveredAt());
    }
}
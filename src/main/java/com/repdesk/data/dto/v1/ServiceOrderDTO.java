package com.repdesk.data.dto.v1;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.repdesk.enums.PaymentMethod;
import com.repdesk.enums.ServiceOrderStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.LastModifiedDate;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@JsonPropertyOrder(
        {
                "id", "clientName", "deviceModel", "protocol", "contactNumber", "status", "problem", "turnsOn",
                "screenWorking", "touchWorking", "chargingWorking", "physicalDamage", "wetDevice", "observations", "budgetAmount",
                "paymentMethod", "paymentAmount", "secondPaymentMethod", "secondPaymentAmount", "deviceReceivedOn", "deliveredAt"
        })
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceOrderDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String protocol;

    private String clientName;

    @NotBlank
    @Size(max = 100)
    private String deviceModel;

    private String contactNumber;

    private ServiceOrderStatus status;

    private String problem;

    private Boolean turnsOn;

    private Boolean screenWorking;

    private Boolean touchWorking;

    private Boolean chargingWorking;

    private Boolean physicalDamage;

    private boolean wetDevice;

    private String observations;

    private PaymentMethod paymentMethod;
    private BigDecimal paymentAmount;

    private PaymentMethod secondPaymentMethod;
    private BigDecimal secondPaymentAmount;

    @Column(precision = 10, scale = 2)
    private BigDecimal budgetAmount;

    private String estimatedCompletionTime;

    //Data de recebimento do aparelho
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    @Schema(type = "string", pattern = "dd/MM/yyyy HH:mm", example = "18/12/2026 18:09")
    private LocalDateTime deviceReceivedOn;

    //Data de entrega
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    @Schema(type = "string", format = "date-time", pattern = "dd/MM/yyyy HH:mm", example = "19/12/2026 18:00")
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

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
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

    public BigDecimal getBudgetAmount() {
        return budgetAmount;
    }

    public void setBudgetAmount(BigDecimal budgetAmount) {
        this.budgetAmount = budgetAmount;
    }

    public String getEstimatedCompletionTime() {
        return estimatedCompletionTime;
    }

    public void setEstimatedCompletionTime(String estimatedCompletionTime) {
        this.estimatedCompletionTime = estimatedCompletionTime;
    }

    public LocalDateTime getDeviceReceivedOn() {
        return deviceReceivedOn;
    }

    public void setDeviceReceivedOn(LocalDateTime deviceReceivedOn) {
        this.deviceReceivedOn = deviceReceivedOn;
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(LocalDateTime deliveredAt) {
        this.deliveredAt = deliveredAt;
    }
}
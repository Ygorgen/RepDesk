package com.repdesk.data.dto.v1;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.repdesk.enums.ServiceOrderStatus;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PublicServiceOrderDTO implements Serializable {

    private String protocol;
    private String deviceModel;
    private ServiceOrderStatus status;
    private String problem;
    private Boolean turnsOn;
    private Boolean screenWorking;
    private Boolean touchWorking;
    private Boolean chargingWorking;
    private Boolean physicalDamage;
    private boolean wetDevice;
    private String observations;
    private BigDecimal budgetAmount;

    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime deviceReceivedOn;

    private String estimatedCompletionTime;

    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime deliveredAt;

    public PublicServiceOrderDTO() {
    }

    public String getProtocol() {
        return protocol;
    }

    public void setProtocol(String protocol) {
        this.protocol = protocol;
    }

    public String getDeviceModel() {
        return deviceModel;
    }

    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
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
}
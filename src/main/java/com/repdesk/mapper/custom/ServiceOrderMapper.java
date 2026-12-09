package com.repdesk.mapper.custom;

import com.repdesk.data.dto.v1.ServiceOrderDTO;
import com.repdesk.model.ServiceOrder;
import org.springframework.stereotype.Service;

@Service
public class ServiceOrderMapper {

    public ServiceOrderDTO convertEntityToDTO(ServiceOrder serviceOrder) {

        ServiceOrderDTO dto = new ServiceOrderDTO();

        dto.setId(serviceOrder.getId());
        dto.setProtocol(serviceOrder.getProtocol());
        dto.setClientName(serviceOrder.getClientName());
        dto.setContactNumber(serviceOrder.getContactNumber());
        dto.setStatus(serviceOrder.getStatus());
        dto.setProblem(serviceOrder.getProblem());

        dto.setTurnsOn(serviceOrder.getTurnsOn());
        dto.setScreenWorking(serviceOrder.getScreenWorking());
        dto.setTouchWorking(serviceOrder.getTouchWorking());
        dto.setChargingWorking(serviceOrder.getChargingWorking());
        dto.setPhysicalDamage(serviceOrder.getPhysicalDamage());
        dto.setWetDevice(serviceOrder.isWetDevice());

        // Pagamentos
        dto.setBudgetAmount(serviceOrder.getBudgetAmount());
        dto.setPaymentMethod(serviceOrder.getPaymentMethod());
        dto.setPaymentAmount(serviceOrder.getPaymentAmount());
        dto.setSecondPaymentMethod(serviceOrder.getSecondPaymentMethod());
        dto.setSecondPaymentAmount(serviceOrder.getSecondPaymentAmount());

        dto.setObservations(serviceOrder.getObservations());

        // Datas
        dto.setDeviceReceivedOn(serviceOrder.getDeviceReceivedOn());
        dto.setDeliveredAt(serviceOrder.getDeliveredAt());

        return dto;
    }

    public ServiceOrder convertDTOtoEntity(ServiceOrderDTO dto) {

        ServiceOrder entity = new ServiceOrder();

        entity.setId(dto.getId());
        entity.setProtocol(dto.getProtocol());
        entity.setClientName(dto.getClientName());
        entity.setContactNumber(dto.getContactNumber());
        entity.setStatus(dto.getStatus());
        entity.setProblem(dto.getProblem());

        entity.setTurnsOn(dto.getTurnsOn());
        entity.setScreenWorking(dto.getScreenWorking());
        entity.setTouchWorking(dto.getTouchWorking());
        entity.setChargingWorking(dto.getChargingWorking());
        entity.setPhysicalDamage(dto.getPhysicalDamage());
        entity.setWetDevice(dto.isWetDevice());

        // Pagamentos
        dto.setBudgetAmount(dto.getBudgetAmount());
        entity.setPaymentMethod(dto.getPaymentMethod());
        entity.setPaymentAmount(dto.getPaymentAmount());
        entity.setSecondPaymentMethod(dto.getSecondPaymentMethod());
        entity.setSecondPaymentAmount(dto.getSecondPaymentAmount());

        entity.setObservations(dto.getObservations());

        // Datas
        entity.setDeviceReceivedOn(dto.getDeviceReceivedOn());
        entity.setDeliveredAt(dto.getDeliveredAt());

        return entity;
    }


}

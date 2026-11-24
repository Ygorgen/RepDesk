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
        dto.setBudgetAmount(serviceOrder.getBudgetAmount());

        dto.setTurnsOn(serviceOrder.getTurnsOn());
        dto.setScreenWorking(serviceOrder.getScreenWorking());
        dto.setTouchWorking(serviceOrder.getTouchWorking());
        dto.setChargingWorking(serviceOrder.getChargingWorking());
        dto.setPhysicalDamage(serviceOrder.getPhysicalDamage());
        dto.setWetDevice(serviceOrder.isWetDevice());
        dto.setReceivedAt(serviceOrder.getReceivedAt());
        dto.setDeliveredAt(serviceOrder.getDeliveredAt());

        return dto;
    }

    public ServiceOrder convertDTOtoEntity(ServiceOrderDTO dto){

        ServiceOrder entity = new ServiceOrder();

        entity.setId(dto.getId());
        entity.setProtocol(dto.getProtocol());
        entity.setClientName(dto.getClientName());
        entity.setContactNumber(dto.getContactNumber());
        entity.setStatus(dto.getStatus());
        entity.setProblem(dto.getProblem());
        entity.setBudgetAmount(dto.getBudgetAmount());

        entity.setTurnsOn(dto.getTurnsOn());
        entity.setScreenWorking(dto.getScreenWorking());
        entity.setTouchWorking(dto.getTouchWorking());
        entity.setChargingWorking(dto.getChargingWorking());
        entity.setPhysicalDamage(dto.getPhysicalDamage());
        entity.setWetDevice(dto.isWetDevice());
        entity.setBudgetAmount(dto.getBudgetAmount());
        entity.setDeliveredAt(dto.getDeliveredAt());

        return entity;
    }


}

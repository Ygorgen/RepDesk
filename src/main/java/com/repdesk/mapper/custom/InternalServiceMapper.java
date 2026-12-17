package com.repdesk.mapper.custom;

import com.repdesk.data.dto.v1.InternalServiceDTO;
import com.repdesk.model.InternalService;
import org.springframework.stereotype.Service;

@Service
public class InternalServiceMapper {

    public InternalServiceDTO convertEntityToDTO(InternalService internalService) {

        InternalServiceDTO dto = new InternalServiceDTO();

        dto.setId(internalService.getId());
        dto.setDeviceModel(internalService.getDeviceModel());
        dto.setServicePerformed(internalService.getServicePerformed());
        dto.setCost(internalService.getCost());
        dto.setAmountCharged(internalService.getAmountCharged());
        dto.setProfit(internalService.getProfit());
        dto.setProtocol(internalService.getProtocol());

        return dto;
    }

    public InternalService convertDTOtoEntity(InternalServiceDTO dto) {

        InternalService entity = new InternalService();

        entity.setId(dto.getId());
        entity.setDeviceModel(dto.getDeviceModel());
        entity.setServicePerformed(dto.getServicePerformed());
        entity.setCost(dto.getCost());
        entity.setAmountCharged(dto.getAmountCharged());
        entity.setProtocol(dto.getProtocol());

        return entity;
    }

    public void updateEntityFromDTO(InternalServiceDTO dto, InternalService entity) {
        entity.setDeviceModel(dto.getDeviceModel());
        entity.setServicePerformed(dto.getServicePerformed());
        entity.setCost(dto.getCost());
        entity.setAmountCharged(dto.getAmountCharged());
    }
}
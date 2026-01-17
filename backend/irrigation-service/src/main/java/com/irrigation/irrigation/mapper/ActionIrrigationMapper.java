package com.irrigation.irrigation.mapper;

import com.irrigation.irrigation.dto.ActionIrrigationDTO;
import com.irrigation.irrigation.entity.ActionIrrigation;
import org.mapstruct.Mapper;

/**
 * MapStruct mapper for ActionIrrigation entity and DTO conversion
 */
@Mapper(componentModel = "spring")
public interface ActionIrrigationMapper {

    ActionIrrigationDTO toDTO(ActionIrrigation action);

    ActionIrrigation toEntity(ActionIrrigationDTO dto);
}

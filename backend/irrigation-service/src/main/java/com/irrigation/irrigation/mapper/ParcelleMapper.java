package com.irrigation.irrigation.mapper;

import com.irrigation.irrigation.dto.ParcelleDTO;
import com.irrigation.irrigation.entity.Parcelle;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper for Parcelle entity and DTO conversion
 */
@Mapper(componentModel = "spring")
public interface ParcelleMapper {

    ParcelleDTO toDTO(Parcelle parcelle);

    Parcelle toEntity(ParcelleDTO dto);

    void updateEntityFromDTO(ParcelleDTO dto, @MappingTarget Parcelle parcelle);
}

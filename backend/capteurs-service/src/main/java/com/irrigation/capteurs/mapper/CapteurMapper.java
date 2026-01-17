package com.irrigation.capteurs.mapper;

import com.irrigation.capteurs.dto.CapteurDTO;
import com.irrigation.capteurs.entity.Capteur;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper for Capteur entity and DTO conversion
 */
@Mapper(componentModel = "spring")
public interface CapteurMapper {

    CapteurDTO toDTO(Capteur capteur);

    Capteur toEntity(CapteurDTO dto);

    void updateEntityFromDTO(CapteurDTO dto, @MappingTarget Capteur capteur);
}

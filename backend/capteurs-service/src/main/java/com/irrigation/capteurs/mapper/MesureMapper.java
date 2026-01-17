package com.irrigation.capteurs.mapper;

import com.irrigation.capteurs.dto.MesureDTO;
import com.irrigation.capteurs.entity.Mesure;
import org.mapstruct.Mapper;

/**
 * MapStruct mapper for Mesure entity and DTO conversion
 */
@Mapper(componentModel = "spring")
public interface MesureMapper {

    MesureDTO toDTO(Mesure mesure);

    Mesure toEntity(MesureDTO dto);
}

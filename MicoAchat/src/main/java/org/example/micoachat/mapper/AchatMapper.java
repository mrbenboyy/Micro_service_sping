package org.example.micoachat.mapper;

import org.example.micoachat.dto.AchatReqDto;
import org.example.micoachat.dto.AchatResDto;
import org.example.micoachat.entities.Achat;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AchatMapper {

    Achat toEntity(AchatReqDto achatReqDto);

    @Mapping(target = "products", ignore = true)
    AchatResDto toDto(Achat achat);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(AchatReqDto achatReqDto, @MappingTarget Achat achat);
}

package com.inco.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.inco.dto.Entid4114Dto;
import com.inco.model.Entid4114;

@Mapper(componentModel = "spring")
public interface Entid4114Mapper {
    Entid4114Mapper INSTANCE = Mappers.getMapper(Entid4114Mapper.class);

    Entid4114Dto toDto(Entid4114 entity);
    Entid4114 toEntity(Entid4114Dto dto);

    List<Entid4114Dto> toDtoList(List<Entid4114> entities);
    List<Entid4114> toEntityList(List<Entid4114Dto> dtos);
}

package com.inco.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.inco.dto.Entid4114Dto;
import com.inco.model.Entid4114;

@Mapper(componentModel = "spring")
public interface Entid4114Mapper {
    Entid4114Dto toDto(Entid4114 entity);
    Entid4114 toEntity(Entid4114Dto dto);
}

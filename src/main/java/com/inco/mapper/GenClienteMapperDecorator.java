package com.inco.mapper;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.inco.dto.GenClienteDto;
import com.inco.model.GenCliente;

@Component
@Primary
public class GenClienteMapperDecorator implements GenClienteMapper {

    private final GenClienteMapper delegate;

    @Autowired
    public GenClienteMapperDecorator(@Qualifier("genClienteMapperImpl") GenClienteMapper delegate) {
        this.delegate = delegate;
    }

    @Override
    public GenClienteDto toDto(GenCliente entity) {
        GenClienteDto dto = delegate.toDto(entity);
        // lógica extra
        return dto;
    }

    // Los demás métodos se delegan sin cambios:
    @Override
    public GenCliente toEntity(GenClienteDto dto) {
        return delegate.toEntity(dto);
    }

    @Override
    public List<GenClienteDto> toDtoList(List<GenCliente> list) {
        return list.stream().map(this::toDto).toList();
    }

    @Override
    public List<GenCliente> toEntityList(List<GenClienteDto> list) {
        return delegate.toEntityList(list);
    }
}
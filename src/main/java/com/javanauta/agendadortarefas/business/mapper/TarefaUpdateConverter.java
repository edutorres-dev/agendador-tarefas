package com.javanauta.agendadortarefas.business.mapper;

import com.javanauta.agendadortarefas.business.dto.TarefasDTORecord;
import com.javanauta.agendadortarefas.infrastructure.entity.TarefasEntity;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

// Mapper responsável por atualizar uma Entity usando os dados do DTO.
@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface TarefaUpdateConverter {

    // Atualiza a Entity com os dados do DTO, ignorando campos nulos.
    void updateTarefas(TarefasDTORecord dto, @MappingTarget TarefasEntity entity);
}

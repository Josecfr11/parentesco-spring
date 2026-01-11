package com.pgadmin.pgadminconexion.mappers.parentescos;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import com.pgadmin.pgadminconexion.dtos.parentescos.ParentescoUpdateDTO;
import com.pgadmin.pgadminconexion.entities.Parentesco;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ParentescoMapper {

    void updateEntityFromDto(ParentescoUpdateDTO dto, @MappingTarget Parentesco target);

    ParentescoUpdateDTO toDto(Parentesco entity);
}
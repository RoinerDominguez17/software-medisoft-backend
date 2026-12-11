package com.medisoftbackend.pacientes.mapper;

import com.medisoftbackend.pacientes.dto.PacienteCreateDTO;
import com.medisoftbackend.pacientes.dto.PacienteResponseDTO;
import com.medisoftbackend.pacientes.entity.Paciente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PacienteMapper {

    PacienteResponseDTO toDTO(Paciente paciente);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "municipio", ignore = true)
    @Mapping(target = "estado", constant = "true")
    Paciente toEntity(PacienteCreateDTO dto);

}

package com.medisoftbackend.pacientes.mapper;

import com.medisoftbackend.pacientes.dto.PacienteCreateDTO;
import com.medisoftbackend.pacientes.dto.PacienteResponseDTO;
import com.medisoftbackend.pacientes.dto.PacienteUpdateDTO;
import com.medisoftbackend.pacientes.entity.Paciente;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PacienteMapper {

    @Mapping(source = "municipio.id", target = "municipio")
    PacienteResponseDTO toDTO(Paciente paciente);

    //crear
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "municipio", ignore = true)
    @Mapping(target = "estado", constant = "true")
    Paciente toEntity(PacienteCreateDTO dto);

    //actualizar
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "municipio", ignore = true)
    void updateEntity(PacienteUpdateDTO dto, @MappingTarget Paciente paciente);

    //Listar todos los pacientes
    List<PacienteResponseDTO> toResponseDTOList(List<Paciente> pacientes);

}

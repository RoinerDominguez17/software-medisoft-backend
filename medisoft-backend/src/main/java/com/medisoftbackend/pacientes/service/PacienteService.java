package com.medisoftbackend.pacientes.service;

import com.medisoftbackend.pacientes.dto.PacienteCreateDTO;
import com.medisoftbackend.pacientes.dto.PacienteResponseDTO;
import com.medisoftbackend.pacientes.dto.PacienteUpdateDTO;
import com.medisoftbackend.pacientes.entity.Paciente;
import com.medisoftbackend.pacientes.mapper.PacienteMapper;
import com.medisoftbackend.pacientes.repository.PacienteRepository;
import com.medisoftbackend.ubicacion.municipios.Municipio;
import com.medisoftbackend.ubicacion.municipios.MunicipioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PacienteService {

    private final PacienteRepository pacienteRepository;
    private final MunicipioRepository municipioRepository;
    private final PacienteMapper pacienteMapper;

    //Registrar pacientes
    @Transactional
    public PacienteResponseDTO registrarPaciente(PacienteCreateDTO request) {

        if (pacienteRepository.existsByNumeroDocumento(request.numeroDocumento())){
            throw new IllegalArgumentException("Numero de documento ya existe");
        }

        Municipio municipio = municipioRepository.findById(request.municipio()).
                orElseThrow(() -> new EntityNotFoundException("El municipio seleccionado no existe"));

        Paciente paciente = pacienteMapper.toEntity(request);
        paciente.setMunicipio(municipio);

        Paciente pacienteGuardado = pacienteRepository.save(paciente);
        return pacienteMapper.toDTO(pacienteGuardado);
    }

    //Actualizar pacientes
    @Transactional
    public PacienteResponseDTO actualizarPaciente(String numeroDocumento, PacienteUpdateDTO pacienteUpdate) {

        Paciente pacienteExistente = pacienteRepository.findByNumeroDocumento(numeroDocumento)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        pacienteMapper.updateEntity(pacienteUpdate, pacienteExistente);

        if (pacienteUpdate.municipio() != null){
            Municipio municipio = municipioRepository.findById(pacienteUpdate.municipio())
                    .orElseThrow(() -> new RuntimeException("Municipio no encontrado"));

            pacienteExistente.setMunicipio(municipio);
        }

        Paciente pacienteGuardado = pacienteRepository.save(pacienteExistente);
        return pacienteMapper.toDTO(pacienteGuardado);
    }

    //Consultar registro de pacientes
    @Transactional(readOnly = true)
    public List<PacienteResponseDTO> listadoPacientes() {

        List<Paciente> pacientes = pacienteRepository.findAll();

        return pacienteMapper.toResponseDTOList(pacientes);
    }

    //Consulta de paciente por identificación
    @Transactional(readOnly = true)
    public PacienteResponseDTO consultarPacientePorIdentificacion(String numeroDocumento) {

        Paciente paciente = pacienteRepository.findByNumeroDocumento(numeroDocumento)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        return pacienteMapper.toDTO(paciente);
    }

    @Transactional
    public void eliminarPaciente(String numeroDocumento) {
        Paciente pacienteExistente = pacienteRepository.findByNumeroDocumento(numeroDocumento)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        pacienteRepository.delete(pacienteExistente);
    }
}

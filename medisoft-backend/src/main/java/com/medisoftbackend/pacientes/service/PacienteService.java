package com.medisoftbackend.pacientes.service;

import com.medisoftbackend.pacientes.dto.PacienteCreateDTO;
import com.medisoftbackend.pacientes.dto.PacienteResponseDTO;
import com.medisoftbackend.pacientes.entity.Paciente;
import com.medisoftbackend.pacientes.repository.PacienteRepository;
import com.medisoftbackend.ubicacion.municipios.Municipio;
import com.medisoftbackend.ubicacion.municipios.MunicipioRepository;
import com.medisoftbackend.ubicacion.paises.Pais;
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

    @Transactional
    public PacienteResponseDTO registrarPaciente(PacienteCreateDTO request) {

        if (pacienteRepository.existsByNumeroDocumento(request.numeroDocumento())){
            throw new IllegalArgumentException("Numero de documento ya existe");
        }

        Municipio municipio = municipioRepository.findById(request.idMunicipio()).
                orElseThrow(() -> new EntityNotFoundException("El municipio seleccionado no existe"));

        Paciente paciente = new Paciente();

        paciente.setNumeroDocumento(request.numeroDocumento());
        paciente.setPrimerNombre(request.primerNombre());
        paciente.setSegundoNombre(request.segundoNombre());
        paciente.setPrimerApellido(request.primerApellido());
        paciente.setSegundoApellido(request.segundoApellido());
        paciente.setSexo(request.sexo());
        paciente.setFechaNacimiento(request.fechaNacimiento());
        paciente.setEmail(request.email());
        paciente.setMunicipio(municipio);
        paciente.setDireccion(request.direccion());
        paciente.setTelefono(request.telefono());
        paciente.setCelular(request.celular());
        paciente.setEps(request.eps());
        paciente.setRegimen(request.regimen());
        paciente.setEstado(true);

        Paciente pacienteGuardado = pacienteRepository.save(paciente);
        return convertirADTO(pacienteGuardado);
    }

    @Transactional(readOnly = true)
    public List<Paciente> listadoPacientes() {
        return pacienteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Paciente consultarPaciente(String numeroDocumento) {
        return pacienteRepository.findByNumeroDocumento(numeroDocumento).orElseThrow(()
                -> new RuntimeException("Paciente no encontrado"));
    }

    @Transactional
    public Paciente actualizarPaciente(String numeroDocumento, Paciente datosNuevos) {

        Paciente pacienteExistente = consultarPaciente(numeroDocumento);

        pacienteExistente.setPrimerNombre(datosNuevos.getPrimerNombre());
        pacienteExistente.setSegundoNombre(datosNuevos.getSegundoNombre());
        pacienteExistente.setPrimerApellido(datosNuevos.getPrimerApellido());
        pacienteExistente.setSegundoApellido(datosNuevos.getSegundoApellido());
        pacienteExistente.setDireccion(datosNuevos.getDireccion());
        pacienteExistente.setTelefono(datosNuevos.getTelefono());
        pacienteExistente.setEmail(datosNuevos.getEmail());
        pacienteExistente.setCelular(datosNuevos.getCelular());
        pacienteExistente.setSexo(datosNuevos.getSexo());
        pacienteExistente.setEps(datosNuevos.getEps());
        pacienteExistente.setEstado(datosNuevos.getEstado());

        return pacienteRepository.save(pacienteExistente);
    }

    @Transactional
    public void eliminarPaciente(String numeroDocumento) {
        Paciente pacienteExistente = consultarPaciente(numeroDocumento);
        pacienteRepository.delete(pacienteExistente);
    }
}

package com.medisoftbackend.paciente;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public Paciente registrarPaciente(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    public List<Paciente> listaPacientes() {
        return pacienteRepository.findAll();
    }

    public Paciente consultarPaciente(String numeroDocumento) {
        return pacienteRepository.findByNumeroDocumento(numeroDocumento).orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
    }

    public Paciente editarPaciente(String numeroDocumento, Paciente datosNuevos) {
        Paciente pacienteExistente = consultarPaciente(numeroDocumento);

        pacienteExistente.setNombres(datosNuevos.getNombres());
        pacienteExistente.setApellidos(datosNuevos.getApellidos());
        pacienteExistente.setDireccion(datosNuevos.getDireccion());
        pacienteExistente.setTelefono(datosNuevos.getTelefono());
        pacienteExistente.setEmail(datosNuevos.getEmail());
        pacienteExistente.setCelular(datosNuevos.getCelular());
        pacienteExistente.setSexo(datosNuevos.getSexo());
        pacienteExistente.setEps(datosNuevos.getEps());
        pacienteExistente.setEstado(datosNuevos.getEstado());

        return pacienteRepository.save(pacienteExistente);
    }

    public void eliminarPaciente(String numeroDocumento) {
        Paciente pacienteExistente = consultarPaciente(numeroDocumento);
        pacienteRepository.delete(pacienteExistente);
    }

}

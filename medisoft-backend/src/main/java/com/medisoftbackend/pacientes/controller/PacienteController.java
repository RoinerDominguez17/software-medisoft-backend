package com.medisoftbackend.pacientes.controller;

import com.medisoftbackend.pacientes.dto.PacienteCreateDTO;
import com.medisoftbackend.pacientes.entity.Paciente;
import com.medisoftbackend.pacientes.service.PacienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
public class PacienteController {

    private final PacienteService pacienteService;

    //1. Registrar: POST http://localhost:8080/api/pacientes
    @PostMapping
    public ResponseEntity<?> registroPaciente(@Valid @RequestBody Paciente paciente){
        return ResponseEntity.ok(pacienteService.registrarPaciente(paciente));
    }

    //2. Consultar todos: GET http://localhost:8080/api/pacientes
    @GetMapping
    public ResponseEntity<?> listadoPacientes(){
        List<Paciente> pacientes = pacienteService.listadoPacientes();

        return ResponseEntity.ok(pacientes);
    }

    //3. Consultar por documento: GET http://localhost:8080/api/pacientes/1045678901
    @GetMapping("/{numeroDocumento}")
    public ResponseEntity<?> consultaPorDocumento(@PathVariable String numeroDocumento){

        return ResponseEntity.ok(pacienteService.consultarPaciente(numeroDocumento));
    }

    //4. Editar: PUT http://localhost:8080/api/pacientes/1045678901
    @PutMapping("/{numeroDocumento}")
    public ResponseEntity<?> actualizarPaciente(@Valid @PathVariable String numeroDocumento,
                                                @RequestBody Paciente paciente){
        return ResponseEntity.ok(pacienteService.actualizarPaciente(numeroDocumento,paciente));
    }

    // 5. Eliminar: DELETE http://localhost:8080/api/pacientes/1045678901
    @DeleteMapping("/{numeroDocumento}")
    public ResponseEntity<?> eliminarPaciente(@PathVariable String numeroDocumento){
        pacienteService.eliminarPaciente(numeroDocumento);
        return ResponseEntity.ok("Paciente eliminado correctamente");
    }
}

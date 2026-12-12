package com.medisoftbackend.pacientes.controller;

import com.medisoftbackend.pacientes.dto.PacienteCreateDTO;
import com.medisoftbackend.pacientes.dto.PacienteResponseDTO;
import com.medisoftbackend.pacientes.dto.PacienteUpdateDTO;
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
    public ResponseEntity<PacienteResponseDTO> registroPaciente(@Valid @RequestBody PacienteCreateDTO pacienteDTO){
        return ResponseEntity.ok(pacienteService.registrarPaciente(pacienteDTO));
    }

    //2. Consultar todos: GET http://localhost:8080/api/pacientes
    @GetMapping
    public ResponseEntity<List<PacienteResponseDTO> > consultarListadoPacientes(){

        return ResponseEntity.ok(pacienteService.listadoPacientes());
    }

    //3. Consultar por documento: GET http://localhost:8080/api/pacientes/1045678901
    @GetMapping("/{numeroDocumento}")
    public ResponseEntity<?> consultaPorDocumento(@PathVariable String numeroDocumento){

        return ResponseEntity.ok(pacienteService.consultarPacientePorIdentificacion(numeroDocumento));
    }

    //4. Editar: PUT http://localhost:8080/api/pacientes/1045678901
    @PutMapping("/{numeroDocumento}")
    public ResponseEntity<PacienteResponseDTO> actualizarPaciente(@PathVariable String numeroDocumento, @Valid
                                                @RequestBody PacienteUpdateDTO pacienteDTO){
        return ResponseEntity.ok(pacienteService.actualizarPaciente(numeroDocumento,pacienteDTO));
    }

    // 5. Eliminar: DELETE http://localhost:8080/api/pacientes/1045678901
    @DeleteMapping("/{numeroDocumento}")
    public ResponseEntity<?> eliminarPaciente(@PathVariable String numeroDocumento){
        pacienteService.eliminarPaciente(numeroDocumento);
        return ResponseEntity.ok("Paciente eliminado correctamente");
    }
}

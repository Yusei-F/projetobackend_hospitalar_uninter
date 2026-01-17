package com.uninter.sghss.controller;

import com.uninter.sghss.model.Paciente;
import com.uninter.sghss.service.PacienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @PostMapping
    public Paciente cadastrar(@RequestBody Paciente paciente) {
        return pacienteService.cadastrar(paciente);
    }

    @GetMapping
    public List<Paciente> listar() {
        return pacienteService.listarTodos();
    }
}

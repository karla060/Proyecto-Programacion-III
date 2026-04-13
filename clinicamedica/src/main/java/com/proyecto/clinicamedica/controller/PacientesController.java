package com.proyecto.clinicamedica.controller;

import com.proyecto.clinicamedica.models.Pacientes;
import com.proyecto.clinicamedica.models.Citas;
import com.proyecto.clinicamedica.service.PacienteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // importante para Angular
public class PacientesController {

    @Autowired
    private PacienteService service;

   
    @GetMapping("/pacientes")
    public List<Pacientes> obtenerPacientes() {
        return service.obtenerPacientes();
    }

  
   /*  @PostMapping("/registrarPaciente")
    public Pacientes registrarPaciente(@RequestBody Pacientes paciente) {
        return service.guardarPaciente(paciente);
    }*/

  
    @PostMapping("/registroCompleto")
    public Citas registrarCompleto(@RequestBody Pacientes paciente) {
        return service.registrarPacienteYAsignarCita(paciente);
    }
}
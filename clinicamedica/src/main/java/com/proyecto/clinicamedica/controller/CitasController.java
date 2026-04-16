package com.proyecto.clinicamedica.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.clinicamedica.DTO.CitaRequestDTO;
import com.proyecto.clinicamedica.DTO.CitasResponseDTO;
import com.proyecto.clinicamedica.models.Citas;
import com.proyecto.clinicamedica.service.CitasService;

@RestController
@RequestMapping("/api/v1/citas")
@CrossOrigin(origins = "*")
public class CitasController {

    @Autowired
    private CitasService citasService;

    @PostMapping
    public Citas crearCita(@RequestBody CitaRequestDTO dto) {
        return citasService.solicitarCita(dto);
    }

    @GetMapping
public CitasResponseDTO obtenerCitas() {
    return citasService.obtenerCitasSeparadas();
}
}

package com.proyecto.clinicamedica.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.clinicamedica.DTO.CitaRequestDTO;
import com.proyecto.clinicamedica.DTO.CitasResponseDTO;
import com.proyecto.clinicamedica.models.Citas;
import com.proyecto.clinicamedica.models.Medicos;
import com.proyecto.clinicamedica.models.Pacientes;
import com.proyecto.clinicamedica.repository.CitasRepository;
import com.proyecto.clinicamedica.repository.MedicosRepository;
import com.proyecto.clinicamedica.repository.PacientesRepository;
import java.sql.Date;
import java.util.List;

@Service
public class CitasService {

    @Autowired
    private PacientesRepository pacientesRepo;

    @Autowired
    private MedicosRepository medicosRepo;

    @Autowired
    private CitasRepository citasRepo;

    public Citas solicitarCita(CitaRequestDTO dto) {

        Pacientes paciente = pacientesRepo.findById(dto.getPaciente_id())
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        Medicos medico = medicosRepo.findById(dto.getMedico_id())
                .orElseThrow(() -> new RuntimeException("Médico no encontrado"));

        if (!medico.getDisponible()) {
            throw new RuntimeException("Médico no disponible");
        }

        Citas cita = new Citas();
        cita.setPaciente(paciente);
        cita.setMedico(medico);
        cita.setFechaCita(java.sql.Date.valueOf(dto.getFecha()));
        cita.setHoraCita(java.sql.Time.valueOf(dto.getHora()));
        cita.setUbicacion("Consultorio 1");

        return citasRepo.save(cita);
    }

    public CitasResponseDTO obtenerCitasSeparadas() {

    Date hoy = new Date(System.currentTimeMillis());

    List<Citas> pasadas = citasRepo.findByFechaCitaBefore(hoy);
    List<Citas> futuras = citasRepo.findByFechaCitaGreaterThanEqual(hoy);

    CitasResponseDTO response = new CitasResponseDTO();
    response.setPasadas(pasadas);
    response.setFuturas(futuras);

    return response;
}
}

package com.proyecto.clinicamedica.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.clinicamedica.models.Citas;
import com.proyecto.clinicamedica.models.Medicos;
import com.proyecto.clinicamedica.models.Pacientes;
import com.proyecto.clinicamedica.repository.CitasRepository;
import com.proyecto.clinicamedica.repository.MedicosRepository;
import com.proyecto.clinicamedica.repository.PacientesRepository;
import java.util.List;
@Service
public class PacienteService {

        @Autowired
    private PacientesRepository pacientesRepo; 

    public Pacientes guardarPaciente(Pacientes paciente) {
    return pacientesRepo.save(paciente);
}

public List<Pacientes> obtenerPacientes() {
    return pacientesRepo.findAll();
}
}

/*@Service
public class PacienteService {

    @Autowired
    private PacientesRepository pacientesRepo;

    @Autowired
    private MedicosRepository medicosRepo;

    @Autowired
    private CitasRepository citasRepo;

    public Citas registrarPacienteYAsignarCita(Pacientes paciente) {

      
        Pacientes pacienteGuardado = pacientesRepo.save(paciente);

       
        List<Medicos> medicos = medicosRepo.findByDisponibleTrue();

        if (medicos.isEmpty()) {
            throw new RuntimeException("No hay médicos disponibles");
        }

        Medicos medico = medicos.get(0);

        // 3. Crear cita
        Citas cita = new Citas();
        cita.setPaciente(pacienteGuardado);
        cita.setMedico(medico);
        cita.setFecha_cita(new java.sql.Date(System.currentTimeMillis()));
        cita.setHora_cita(new java.sql.Time(System.currentTimeMillis()));
        cita.setUbicacion("Consultorio 1");

        // 4. Guardar cita
        return citasRepo.save(cita);
    }

    public List<Pacientes> obtenerPacientes() {
        return pacientesRepo.findAll();
    }

   
    public Pacientes guardarPaciente(Pacientes paciente) {
        return pacientesRepo.save(paciente);
    } 
}
*/

 
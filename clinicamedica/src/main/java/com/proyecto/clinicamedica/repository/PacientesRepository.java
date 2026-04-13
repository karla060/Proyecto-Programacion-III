package com.proyecto.clinicamedica.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.proyecto.clinicamedica.models.Pacientes;

public interface PacientesRepository extends JpaRepository<Pacientes, Long>  {
    
}

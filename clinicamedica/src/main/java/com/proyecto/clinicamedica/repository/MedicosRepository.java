package com.proyecto.clinicamedica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.proyecto.clinicamedica.models.Medicos;
import java.util.List;

public interface MedicosRepository extends JpaRepository<Medicos, Long> {
    List<Medicos> findByDisponibleTrue();
}

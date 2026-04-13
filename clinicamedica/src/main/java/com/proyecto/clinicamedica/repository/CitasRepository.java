package com.proyecto.clinicamedica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.proyecto.clinicamedica.models.Citas;

public interface CitasRepository extends JpaRepository<Citas, Long> {
}

package com.proyecto.clinicamedica.repository;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.proyecto.clinicamedica.models.Citas;

public interface CitasRepository extends JpaRepository<Citas, Long> {
        List<Citas> findByFechaCitaBefore(Date fecha);

            List<Citas> findByFechaCitaGreaterThanEqual(Date fecha);
}

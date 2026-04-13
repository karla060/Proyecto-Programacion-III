package com.proyecto.clinicamedica.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pacientes")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Pacientes {

    @Id
    @Column(name = "id_paciente")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_paciente;

    private String nombre_completo;
    private java.sql.Date fecha_nacimiento;
    private String direccion;
    private String telefono;

    

}

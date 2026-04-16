package com.proyecto.clinicamedica.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "citas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Citas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_cita;

    @ManyToOne
    @JoinColumn(name = "id_paciente")
    private Pacientes paciente;

    @ManyToOne
    @JoinColumn(name = "id_medico")
    private Medicos medico;

    @Column(name = "fecha_cita")
    private java.sql.Date fechaCita;

    @Column(name = "hora_cita")
    private java.sql.Time horaCita;

    private String ubicacion;
}
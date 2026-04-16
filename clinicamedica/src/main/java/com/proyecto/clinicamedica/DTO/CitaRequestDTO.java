package com.proyecto.clinicamedica.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CitaRequestDTO {
    private Long paciente_id;
    private Long medico_id;
    private String fecha;
    private String hora;
    private String observaciones;


}

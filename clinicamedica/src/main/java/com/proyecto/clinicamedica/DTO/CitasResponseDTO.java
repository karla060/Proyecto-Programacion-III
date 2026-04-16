package com.proyecto.clinicamedica.DTO;

import com.proyecto.clinicamedica.models.Citas;
import lombok.Data;
import java.util.List;

@Data
public class CitasResponseDTO {

    private List<Citas> pasadas;
    private List<Citas> futuras;
}

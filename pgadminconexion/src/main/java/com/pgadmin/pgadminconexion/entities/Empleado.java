package com.pgadmin.pgadminconexion.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Empleado {
    Long id;
    String nombre;
    int salario;
    String departamento;
    boolean esSupervisor;
}

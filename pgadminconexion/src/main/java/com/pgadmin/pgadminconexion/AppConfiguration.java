package com.pgadmin.pgadminconexion;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pgadmin.pgadminconexion.entities.Empleado;

@Configuration
public class AppConfiguration {

    @Bean
    public List<Empleado> obtenerEmpleados() {
        return List.of(
                new Empleado(1L, "Ana", 85000, "IT", true),
                new Empleado(2L, "Bruno", 55000, "Ventas", false),
                new Empleado(3L, "Carlos", 90000, "IT", true),
                new Empleado(4L, "Diana", 70000, "Ventas", false),
                new Empleado(5L, "Elena", 40000, "RRHH", false),
                new Empleado(6L, "Fernando", 65000, "IT", false));
    }
}

package com.pgadmin.pgadminconexion.dtos.parentescos;

import lombok.Data;

// Utilizamos este DTO para encapsular todos los filtros
@Data 
public class ParentescoFilterDTO {
    
    // Los campos son de tipo Objeto (Long, String, Boolean) para aceptar NULL si se omiten
    private Long id;
    private String parentesco; // Usamos 'nombre' en lugar de 'parentesco' para consistencia con la Entidad
    private Boolean status; 
    
    // Aquí puedes añadir más campos de filtro si los necesitas
}
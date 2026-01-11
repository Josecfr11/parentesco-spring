package com.pgadmin.pgadminconexion.dtos.parentescos;

import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
@NoArgsConstructor
public class ParentescoUpdateDTO {

    @NotBlank(message = "El nombre es obligatorio.")
    private String name;

    @NotNull(message = "El estado no puede ser nulo.")
    private Boolean status;
}
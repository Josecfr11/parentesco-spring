package com.pgadmin.pgadminconexion.entities;

import java.time.LocalDateTime;

import javax.swing.text.StyledEditorKit.BoldAction;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="parentescos")
public class Parentesco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parentesco")
    private Long id;

    @NotNull(message = "Hola")
    @Column(name = "parentesco")
    private String name;

    @NotNull(message = "Hola2")
    @Column(name = "opc_status")
    private Boolean status;

    @Column(name = "fecha_registro", nullable = true)
    @CreationTimestamp
    private LocalDateTime fechaRegistro;

}

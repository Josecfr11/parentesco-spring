package com.pgadmin.pgadminconexion.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pgadmin.pgadminconexion.dtos.parentescos.ParentescoFilterDTO;
import com.pgadmin.pgadminconexion.dtos.parentescos.ParentescoUpdateDTO;
import com.pgadmin.pgadminconexion.entities.Empleado;
import com.pgadmin.pgadminconexion.entities.Parentesco;
import com.pgadmin.pgadminconexion.mappers.parentescos.ParentescoMapper;
import com.pgadmin.pgadminconexion.services.ParentescosService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/parentescos")
@RequiredArgsConstructor
public class ParentescosController {

    private final ParentescosService parentescosService;
    private final ParentescoMapper parentescoMapper;

    @GetMapping()
    public ResponseEntity<List<Parentesco>> getParentescos() {
        List<Parentesco> parentescos = parentescosService.findAll();
        if (parentescos.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(parentescos);
    }

    @PostMapping("/crear")
    public ResponseEntity<Parentesco> crearParentesco(@RequestBody Parentesco parentesco) {
        Parentesco parentescoCreado = parentescosService.save(parentesco);
        return ResponseEntity.status(HttpStatus.CREATED).body(parentescoCreado);
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<ParentescoUpdateDTO> actualizarParentesco(@Valid @RequestBody ParentescoUpdateDTO parentescoDto, @PathVariable Long id) {

        Parentesco parentescoActualizado = parentescosService.update(id, parentescoDto);

        ParentescoUpdateDTO dtoRespuesta = parentescoMapper.toDto(parentescoActualizado);
        return ResponseEntity.ok(dtoRespuesta);

    }

    @PostMapping("/filtro")
    public ResponseEntity<Page<Parentesco>> buscarParentescos(
        @RequestBody ParentescoFilterDTO filtros, Pageable pageable) {
        
        // Pasar el DTO completo al servicio
        Page<Parentesco> page = parentescosService.buscarPorFiltros(filtros, pageable);
        
        if (page.isEmpty()) {
            return ResponseEntity.ok(page); 
        }
        return ResponseEntity.ok(page);
    }

    @GetMapping("/collector")
    public ResponseEntity<?> pruebaCollectors() {
        
        List<Empleado> empleadosObtenidos = parentescosService.trabajarConCollectors();
        
        return ResponseEntity.ok(empleadosObtenidos);
    }

}

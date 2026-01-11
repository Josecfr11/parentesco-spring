package com.pgadmin.pgadminconexion.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.pgadmin.pgadminconexion.dtos.parentescos.ParentescoFilterDTO;
import com.pgadmin.pgadminconexion.dtos.parentescos.ParentescoUpdateDTO;
import com.pgadmin.pgadminconexion.entities.Empleado;
import com.pgadmin.pgadminconexion.entities.Parentesco;

public interface ParentescosService {
    List<Parentesco> findAll();
    Parentesco findById(Long id);
    Parentesco save(Parentesco parentesco);
    Parentesco update(Long id, ParentescoUpdateDTO dto);
    Page<Parentesco> buscarPorFiltros(ParentescoFilterDTO filtros, Pageable pageable);
    List<Empleado> trabajarConCollectors();
}

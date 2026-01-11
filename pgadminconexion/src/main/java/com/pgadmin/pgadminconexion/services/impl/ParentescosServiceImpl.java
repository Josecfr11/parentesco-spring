package com.pgadmin.pgadminconexion.services.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pgadmin.pgadminconexion.dtos.parentescos.ParentescoFilterDTO;
import com.pgadmin.pgadminconexion.dtos.parentescos.ParentescoUpdateDTO;
import com.pgadmin.pgadminconexion.entities.Empleado;
import com.pgadmin.pgadminconexion.entities.Parentesco;
import com.pgadmin.pgadminconexion.exceptions.parentescos.ParentescoNotFoundException;
import com.pgadmin.pgadminconexion.mappers.parentescos.ParentescoMapper;
import com.pgadmin.pgadminconexion.repositories.ParentescosRepository;
import com.pgadmin.pgadminconexion.services.ParentescosService;
import com.pgadmin.pgadminconexion.specifications.ParentescoSpecification;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ParentescosServiceImpl implements ParentescosService {

    private final ParentescosRepository parentescosRepository;
    private final ParentescoMapper parentescoMapper;
    private final List<Empleado> empleadosList;

    @Transactional(readOnly = true)
    @Override
    public List<Parentesco> findAll() {
        return parentescosRepository.findAll();
    }

    @Transactional
    @Override
    public Parentesco save(@NonNull Parentesco parentesco) {
        return parentescosRepository.save(parentesco);
    }

    @Transactional(readOnly = true)
    @Override
    public Parentesco findById(Long id) {
        return parentescosRepository.findById(id)
                .orElse(null);
    }

    @Transactional
    public Parentesco update(Long id, ParentescoUpdateDTO dto) {
        Parentesco parentescoEncontrado = parentescosRepository.findById(id)
                .orElseThrow(() -> new ParentescoNotFoundException("Error el parentesco no existe!"));

        parentescoMapper.updateEntityFromDto(dto, parentescoEncontrado);
        return parentescosRepository.save(parentescoEncontrado);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<Parentesco> buscarPorFiltros(ParentescoFilterDTO filtros, Pageable pageable) {

        Specification<Parentesco> spec = ParentescoSpecification.filtroDinamicoParentesco(
                filtros.getId(),
                filtros.getParentesco(),
                filtros.getStatus());

        return parentescosRepository.findAll(spec, pageable);
    }

    @Override
    public List<Empleado> trabajarConCollectors() {
        return empleadosList;
    }

}

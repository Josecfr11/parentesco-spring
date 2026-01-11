package com.pgadmin.pgadminconexion.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.pgadmin.pgadminconexion.entities.Parentesco;

public interface ParentescosRepository extends JpaRepository<Parentesco, Long>, JpaSpecificationExecutor<Parentesco> {

}

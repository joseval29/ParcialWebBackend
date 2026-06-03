package com.parcial.parcialweb.repository;

import com.parcial.parcialweb.entity.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}

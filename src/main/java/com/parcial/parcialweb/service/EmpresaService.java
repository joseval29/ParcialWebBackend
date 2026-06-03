package com.parcial.parcialweb.service;

import com.parcial.parcialweb.entity.Empresa;
import com.parcial.parcialweb.repository.EmpresaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmpresaService {

    private final EmpresaRepository repository;

    public EmpresaService(EmpresaRepository repository) {
        this.repository = repository;
    }

    public List<Empresa> listar() {
        return repository.findAll();
    }

    public Optional<Empresa> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Empresa crear(Empresa empresa) {
        return repository.save(empresa);
    }

    public Empresa actualizar(Long id, Empresa datos) {
        Empresa empresa = repository.findById(id).orElseThrow();
        empresa.setNombre(datos.getNombre());
        empresa.setNit(datos.getNit());
        empresa.setCiudad(datos.getCiudad());
        empresa.setSector(datos.getSector());
        return repository.save(empresa);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}

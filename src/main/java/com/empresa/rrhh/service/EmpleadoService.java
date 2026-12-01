package com.empresa.rrhh.service;

import com.empresa.rrhh.exception.EmpleadoNoEncontradoException;
import com.empresa.rrhh.model.Empleado;
import com.empresa.rrhh.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoService {

    private final EmpleadoRepository repositorio;

    public EmpleadoService(EmpleadoRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Empleado> listar() {
        return repositorio.findAll();
    }

    public Empleado buscarPorId(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new EmpleadoNoEncontradoException(
                        "No se encontró el empleado con id: " + id));
    }

    public Empleado crear(Empleado e) {
        e.setId(null);
        return repositorio.save(e);
    }

    public Empleado actualizar(Long id, Empleado datos) {
        Empleado existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setCargo(datos.getCargo());
        existente.setSalario(datos.getSalario());
        existente.setEmail(datos.getEmail());
        return repositorio.save(existente);
    }

    public void eliminar(Long id) {
        Empleado existente = buscarPorId(id);
        repositorio.delete(existente);
    }
}

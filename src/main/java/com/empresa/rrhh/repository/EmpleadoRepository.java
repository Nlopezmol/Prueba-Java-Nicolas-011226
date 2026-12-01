package com.empresa.rrhh.repository;

import com.empresa.rrhh.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    List<Empleado> findByCargo(String cargo);

    List<Empleado> findBySalarioGreaterThan(double salario);

    boolean existsByEmail(String email);

    @Query("SELECT AVG(e.salario) FROM Empleado e")
    Double salarioPromedio();
}

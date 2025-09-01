package com.example.clientePruebaTecnica.repositorio;
import com.example.clientePruebaTecnica.modelo.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICiudadRepositorio extends JpaRepository <Ciudad, Integer> {
    @Query("select c from Ciudad c where c.departamento.id = :departamentoId")
    List<Ciudad> findByDepartamentoId(@Param("departamentoId") Integer departamentoId);
}

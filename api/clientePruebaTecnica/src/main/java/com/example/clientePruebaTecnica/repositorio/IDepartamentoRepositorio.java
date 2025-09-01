package com.example.clientePruebaTecnica.repositorio;

import com.example.clientePruebaTecnica.modelo.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface IDepartamentoRepositorio extends JpaRepository<Departamento, Integer> {
    @Query("select d from Departamento d where d.pais.cod_pais = :paisId")
    List<Departamento> findByPaisId(@Param("paisId") Integer paisId);
}
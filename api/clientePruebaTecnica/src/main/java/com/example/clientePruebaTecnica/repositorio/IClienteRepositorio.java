package com.example.clientePruebaTecnica.repositorio;

import com.example.clientePruebaTecnica.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IClienteRepositorio extends JpaRepository <Cliente, Integer> {
    boolean existsByNumeroIdAndMarca_CodMarca(Integer numeroId, Integer codMarca);
}

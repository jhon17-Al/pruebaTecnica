package com.example.clientePruebaTecnica.repositorio;

import com.example.clientePruebaTecnica.modelo.Pais;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPaisRepositorio extends JpaRepository <Pais, Integer> {
}

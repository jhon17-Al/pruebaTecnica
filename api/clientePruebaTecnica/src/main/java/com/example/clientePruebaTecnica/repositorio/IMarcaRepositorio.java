package com.example.clientePruebaTecnica.repositorio;

import com.example.clientePruebaTecnica.modelo.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMarcaRepositorio extends JpaRepository<Marca, Integer> {}

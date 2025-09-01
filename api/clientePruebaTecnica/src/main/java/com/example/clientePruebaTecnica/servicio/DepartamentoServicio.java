package com.example.clientePruebaTecnica.servicio;

import com.example.clientePruebaTecnica.modelo.Departamento;
import com.example.clientePruebaTecnica.repositorio.IDepartamentoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartamentoServicio {
    @Autowired private IDepartamentoRepositorio repo;

    public List<Departamento> listarPorPais(Integer cod_pais) {
        return repo.findByPaisId(cod_pais);
    }
}

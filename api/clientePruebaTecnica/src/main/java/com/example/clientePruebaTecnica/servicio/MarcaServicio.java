package com.example.clientePruebaTecnica.servicio;

import com.example.clientePruebaTecnica.modelo.Marca;
import com.example.clientePruebaTecnica.repositorio.IMarcaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarcaServicio {

    @Autowired
    private IMarcaRepositorio marcaRepositorio;

    public List<Marca> listar() {
        return marcaRepositorio.findAll();
    }
}

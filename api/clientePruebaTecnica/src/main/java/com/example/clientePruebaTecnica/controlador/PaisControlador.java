package com.example.clientePruebaTecnica.controlador;

import com.example.clientePruebaTecnica.modelo.Pais;
import com.example.clientePruebaTecnica.repositorio.IPaisRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/paises")
@CrossOrigin(origins = "*")
public class PaisControlador {

    @Autowired private IPaisRepositorio paisRepositorio;

    @GetMapping
    public List<Pais> listar() {
        return paisRepositorio.findAll();
    }
}

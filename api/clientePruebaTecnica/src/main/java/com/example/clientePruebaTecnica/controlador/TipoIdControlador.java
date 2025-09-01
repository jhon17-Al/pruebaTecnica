package com.example.clientePruebaTecnica.controlador;

import com.example.clientePruebaTecnica.modelo.TipoId;
import com.example.clientePruebaTecnica.repositorio.ITipoIdRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*")
public class TipoIdControlador {

    @Autowired
    private ITipoIdRepositorio repo;

    @GetMapping("/tipos-id")
    public List<TipoId> listar() {
        return repo.findAll();
    }
}

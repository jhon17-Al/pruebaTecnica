package com.example.clientePruebaTecnica.controlador;

import com.example.clientePruebaTecnica.modelo.Departamento;
import com.example.clientePruebaTecnica.servicio.DepartamentoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/departamentos")
@CrossOrigin(origins = "*")
public class DepartamentoControlador {

    @Autowired
    private DepartamentoServicio departamentoServicio;

    @GetMapping
    public List<Departamento> listarPorPais(@RequestParam("paisId") Integer paisId) {
        return departamentoServicio.listarPorPais(paisId);
    }
}

package com.example.clientePruebaTecnica.controlador;

import com.example.clientePruebaTecnica.modelo.Ciudad;
import com.example.clientePruebaTecnica.servicio.CiudadServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/ciudades")
@CrossOrigin(origins = "*")
public class CiudadControlador {

    @Autowired private CiudadServicio ciudadServicio;

    @GetMapping
    public List<Ciudad> listarPorDepartamento(@RequestParam Integer departamentoId) {
        return ciudadServicio.listarPorDepartamento(departamentoId);
    }
}

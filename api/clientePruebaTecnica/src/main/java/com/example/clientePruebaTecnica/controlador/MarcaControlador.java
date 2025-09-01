package com.example.clientePruebaTecnica.controlador;

import com.example.clientePruebaTecnica.modelo.Marca;
import com.example.clientePruebaTecnica.servicio.MarcaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/marcas")
@CrossOrigin(origins = "*")
public class MarcaControlador {

    @Autowired
    private MarcaServicio marcaServicio;

    @GetMapping
    public List<Marca> listar() {
        return marcaServicio.listar();
    }
}
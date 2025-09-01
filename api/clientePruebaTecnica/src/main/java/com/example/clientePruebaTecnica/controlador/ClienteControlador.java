package com.example.clientePruebaTecnica.controlador;

import com.example.clientePruebaTecnica.dto.ClienteRequest;
import com.example.clientePruebaTecnica.modelo.Cliente;
import com.example.clientePruebaTecnica.servicio.ClienteServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*")
public class ClienteControlador {

    @Autowired
    private ClienteServicio servicio;

    @PostMapping("/clientes")
    public ResponseEntity<?> crear(@RequestBody ClienteRequest body) {
        try {
            Cliente guardado = servicio.crearDesdeDto(body);
            return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}

package com.example.clientePruebaTecnica.servicio;

import com.example.clientePruebaTecnica.dto.ClienteRequest;
import com.example.clientePruebaTecnica.modelo.Cliente;
import com.example.clientePruebaTecnica.modelo.TipoId;
import com.example.clientePruebaTecnica.modelo.Pais;
import com.example.clientePruebaTecnica.modelo.Departamento;
import com.example.clientePruebaTecnica.modelo.Ciudad;
import com.example.clientePruebaTecnica.modelo.Marca;
import com.example.clientePruebaTecnica.repositorio.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ClienteServicio {

    @Autowired IClienteRepositorio clienteRepositorio;
    @Autowired ITipoIdRepositorio tipoIdRepositorio;
    @Autowired IPaisRepositorio paisRepositorio;
    @Autowired IDepartamentoRepositorio departamentoRepositorio;
    @Autowired ICiudadRepositorio ciudadRepositorio;
    @Autowired IMarcaRepositorio marcaRepositorio;

    public Cliente crearDesdeDto(ClienteRequest dto) throws Exception {
        Cliente c = new Cliente();
        c.setNumeroId(dto.getNumeroId());
        c.setPrimerNombre(dto.getPrimerNombre());
        c.setSegundoNombre(dto.getSegundoNombre());
        c.setPrimerApellido(dto.getPrimerApellido());
        c.setSegundoApellido(dto.getSegundoApellido());
        c.setDireccion(dto.getDireccion());

        // "YYYY-MM-DD"
        c.setFechaNacimiento(LocalDate.parse(dto.getFechaNacimiento()));

        // FKs: cargamos entidades existentes
        TipoId tipo = tipoIdRepositorio.findById(dto.getTipoId())
                .orElseThrow(() -> new Exception("TipoId no encontrado"));
        Pais pais = paisRepositorio.findById(dto.getPaisId())
                .orElseThrow(() -> new Exception("País no encontrado"));
        Departamento dpto = departamentoRepositorio.findById(dto.getDepartamentoId())
                .orElseThrow(() -> new Exception("Departamento no encontrado"));
        Ciudad ciudad = ciudadRepositorio.findById(dto.getCiudadId())
                .orElseThrow(() -> new Exception("Ciudad no encontrada"));
        Marca marca = marcaRepositorio.findById(dto.getMarcaId())
                .orElseThrow(() -> new Exception("Marca no encontrada"));

        c.setTipoId(tipo);
        c.setPais(pais);
        c.setDepartamento(dpto);
        c.setCiudad(ciudad);
        c.setMarca(marca);

        return clienteRepositorio.save(c);
    }
}

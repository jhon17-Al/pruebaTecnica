package com.example.clientePruebaTecnica.servicio;


import com.example.clientePruebaTecnica.modelo.Pais;
import com.example.clientePruebaTecnica.repositorio.IPaisRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaisServicio {
    @Autowired
    IPaisRepositorio paisRepositorio;
    public  boolean guardar_pais (Pais datosPais) throws Exception{
        try {
            paisRepositorio.save(datosPais);
            return true;
        }catch (Exception error){
            throw new Exception (error.getMessage());
        }
    }
}

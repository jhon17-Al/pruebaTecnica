package com.example.clientePruebaTecnica.servicio;

import com.example.clientePruebaTecnica.modelo.TipoId;
import com.example.clientePruebaTecnica.repositorio.ITipoIdRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TipoIdServicio {
    @Autowired
    ITipoIdRepositorio repositorio;
    public boolean guardar_Tipoid (TipoId datosTipoId) throws Exception{
        try{
        repositorio.save(datosTipoId);
        return true;
    } catch (Exception error){
        throw new Exception(error.getMessage());
    }
    }
}

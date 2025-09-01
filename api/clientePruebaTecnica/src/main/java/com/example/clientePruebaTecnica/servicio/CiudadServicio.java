package com.example.clientePruebaTecnica.servicio;

import com.example.clientePruebaTecnica.modelo.Ciudad;
import com.example.clientePruebaTecnica.repositorio.ICiudadRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CiudadServicio {
@Autowired
ICiudadRepositorio ciudadRepositorio;
    public List<Ciudad> listarPorDepartamento(Integer departamentoId) {
        return ciudadRepositorio.findByDepartamentoId(departamentoId);
    }
public boolean guardar_ciudad (Ciudad datosCiudad) throws Exception{
    try{
        ciudadRepositorio.save(datosCiudad);
        return true;
    }catch (Exception error){
       throw new  Exception (error.getMessage());
    }

}
}

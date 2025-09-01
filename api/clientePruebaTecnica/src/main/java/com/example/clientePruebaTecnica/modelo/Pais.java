package com.example.clientePruebaTecnica.modelo;

import jakarta.persistence.*;

@Entity
@Table(name= "pais")
public class Pais {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cod_pais;
    private String pais;

    public Pais() {
    }

    public Pais(Integer cod_pais, String pais) {
        this.cod_pais = cod_pais;
        this.pais = pais;
    }

    public Integer getCod_pais() {
        return cod_pais;
    }

    public void setCod_pais(Integer cod_pais) {
        this.cod_pais = cod_pais;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
}
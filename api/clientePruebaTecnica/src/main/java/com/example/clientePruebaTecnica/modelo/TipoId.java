package com.example.clientePruebaTecnica.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "tipo_id")
public class TipoId {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codId;
    private String tipo;

    public TipoId() {
    }

    public TipoId(Integer codId, String tipo) {
        this.codId = codId;
        this.tipo = tipo;
    }

    public Integer getCodId() {
        return codId;
    }

    public void setCodId(Integer codId) {
        this.codId = codId;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}


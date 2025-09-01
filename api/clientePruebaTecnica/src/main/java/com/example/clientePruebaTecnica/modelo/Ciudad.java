package com.example.clientePruebaTecnica.modelo;

import jakarta.persistence.*;

@Entity
public class Ciudad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;                 // antes: cod_ciudad

    @Column(nullable = false, length = 100)
    private String nombre;              // antes: ciudad

    @ManyToOne(optional = false)
    @JoinColumn(name = "cod_departamento")   // CORRECCIÓN: antes tenía un typo
    private Departamento departamento;

    public Ciudad() {
    }

    public Ciudad(Integer id, String nombre, Departamento departamento) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }
}


package com.example.clientePruebaTecnica.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Cliente {

    @Id
    private Integer numeroId;           // PK (no autoincrement)
    @Column(nullable = false, length = 60)
    private String primerNombre;
    @Column(length = 60)
    private String segundoNombre;
    @Column(nullable = false, length = 60)
    private String primerApellido;
    @Column(length = 60)
    private String segundoApellido;
    @Column(nullable = false)
    private LocalDate fechaNacimiento;
    @Column(nullable = false, length = 150)
    private String direccion;
    @ManyToOne(optional = false)
    private TipoId tipoId;
    @ManyToOne(optional = false)
    private Pais pais;
    @ManyToOne(optional = false)
    private Departamento departamento;
    @ManyToOne(optional = false)
    private Ciudad ciudad;
    @ManyToOne(optional = false)
    private Marca marca;

    public Cliente() {
    }

    public Cliente(Integer numeroId, String primerNombre, String segundoNombre, String primerApellido, String segundoApellido, LocalDate fechaNacimiento, String direccion, TipoId tipoId, Pais pais, Departamento departamento, Ciudad ciudad, Marca marca) {
        this.numeroId = numeroId;
        this.primerNombre = primerNombre;
        this.segundoNombre = segundoNombre;
        this.primerApellido = primerApellido;
        this.segundoApellido = segundoApellido;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.tipoId = tipoId;
        this.pais = pais;
        this.departamento = departamento;
        this.ciudad = ciudad;
        this.marca = marca;
    }

    public Integer getNumeroId() {
        return numeroId;
    }

    public void setNumeroId(Integer numeroId) {
        this.numeroId = numeroId;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public TipoId getTipoId() {
        return tipoId;
    }

    public void setTipoId(TipoId tipoId) {
        this.tipoId = tipoId;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public Ciudad getCiudad() {
        return ciudad;
    }

    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }
}

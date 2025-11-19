package com.gestion.empleados.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@Table(name = "empleados")
@EqualsAndHashCode(of = "legajo")
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "legajo")
    @JsonProperty("legajo")
    private Long legajo;
    @Column(name = "nombre_empleado")
    @JsonProperty("nombreEmpleado")
    private String nombreEmpleado;
    @Column(name = "apellido_empleado")
    @JsonProperty("apellidoEmpleado")
    private String apellidoEmpleado;
    @JsonProperty("cargo")
    private String cargo;
    @JsonProperty("sucursal")
    private String sucursal;
    @Column(name = "antiguedad_anios")
    @JsonProperty("antiguedadAnios")
    private int antiguedadAnios;


    public void updateEmpleado(DataEmpleado updateEmpleado) {
        if (updateEmpleado.nombreEmpleado() != null) {
            this.nombreEmpleado = updateEmpleado.nombreEmpleado();
        }
        if (updateEmpleado.apellidoEmpleado() != null) {
            this.apellidoEmpleado = updateEmpleado.apellidoEmpleado();
        }
        if (updateEmpleado.cargo() != null) {
            this.cargo = updateEmpleado.cargo();
        }
        if (updateEmpleado.sucursal() != null) {
            this.sucursal = updateEmpleado.sucursal();
        }
        if (updateEmpleado.antiguedadAnios() != 0) {
            this.antiguedadAnios = updateEmpleado.antiguedadAnios();
        }

    }

    public Long getLegajo() {
        return legajo;
    }

    public void setLegajo(Long legajo) {
        this.legajo = legajo;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    public String getApellidoEmpleado() {
        return apellidoEmpleado;
    }

    public void setApellidoEmpleado(String apellidoEmpleado) {
        this.apellidoEmpleado = apellidoEmpleado;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getSucursal() {
        return sucursal;
    }

    public void setSucursal(String sucursal) {
        this.sucursal = sucursal;
    }

    public int getAntiguedadAnios() {
        return antiguedadAnios;
    }

    public void setAntiguedadAnios(int antiguedadAnios) {
        this.antiguedadAnios = antiguedadAnios;
    }
}
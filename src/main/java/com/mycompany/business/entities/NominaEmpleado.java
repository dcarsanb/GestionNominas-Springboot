package com.mycompany.business.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad JPA de la tabla "nominas": guarda el sueldo ya calculado de cada empleado.
 * (La clase Nomina, en business.services, es la que hace el cálculo del sueldo.)
 */
@Entity
@Table(name = "nominas")
public class NominaEmpleado {

    @Id
    @Column(name = "DNI", length = 9)
    private String dni;

    @Column(name = "SUELDO", nullable = false)
    private double sueldo;

    protected NominaEmpleado() {
    }

    public NominaEmpleado(String dni, double sueldo) {
        this.dni = dni;
        this.sueldo = sueldo;
    }

    public String getDni() {
        return dni;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
}
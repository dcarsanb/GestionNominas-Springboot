package com.mycompany.business.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

/**
 * Superclase de Empleado. No tiene tabla propia (@MappedSuperclass):
 * sus campos se guardan en la tabla de la clase hija.
 */
@MappedSuperclass
public class Persona {

    @NotBlank(message = "{empleado.nombre.vacio}")
    @Column(name = "NOMBRE", nullable = false)
    private String nombre;

    @Id
    @Column(name = "DNI", length = 9)
    private String dni;

    @NotNull(message = "{empleado.sexo.invalido}")
    @Pattern(regexp = "[MF]", message = "{empleado.sexo.invalido}")
    @Column(name = "SEXO", nullable = false, length = 1)
    private String sexo;

    /** Constructor vacío: lo necesitan JPA, Spring (formularios) y Jackson (JSON). */
    public Persona() {
    }

    public Persona(String nombre, String dni, String sexo) {
        this.nombre = nombre;
        this.dni = dni;
        this.sexo = sexo;
    }

    public Persona(String nombre, String sexo) {
        this.nombre = nombre;
        this.sexo = sexo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public void imprime(){
        System.out.println("Nombre: "+nombre+" Sexo: "+sexo);
    }
    public String getNombre(){
        return nombre;
    }
    public String getDni(){
        return dni;
    }
    public String getSexo(){
        return sexo;
    }
}
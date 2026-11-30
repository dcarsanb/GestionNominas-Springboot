package com.mycompany.business.entities;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.validation.constraints.NotBlank;

/**
 * Superclase de Empleado. No tiene tabla propia (@MappedSuperclass):
 * sus campos se guardan en la tabla de la clase hija.
 */
@MappedSuperclass
public class Persona {

    @NotBlank
    @Column(name = "NOMBRE", nullable = false)
    private String nombre;

    @Id
    @Column(name = "DNI", length = 9)
    private String dni;

    @Column(name = "SEXO", nullable = false, length = 1)
    private String sexo;

    /** Constructor vacío: lo necesitan JPA (para cargar de la BD) y Spring (para rellenar el formulario). */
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
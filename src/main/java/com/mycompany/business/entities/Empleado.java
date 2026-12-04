package com.mycompany.business.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import com.mycompany.business.exceptions.DatosNoCorrectosException;

/**
 * Entidad JPA de la tabla "empleados".
 * Las validaciones (@Min, @Max...) se aplican en el formulario gracias a @Valid en el controlador.
 */
@Entity
@Table(name = "empleados")
public class Empleado extends Persona{

    @Min(1)
    @Max(10)
    @Column(name = "CATEGORIA")
    private int categoria;

    @Min(0)
    @Column(name = "ANYOS")
    private int anyos;

    /** Constructor vacío: lo necesitan JPA y Spring. */
    public Empleado() {
        categoria = 1;
        anyos = 0;
    }

    public Empleado(String nombre, String dni, String sexo, int categoria, int anyos) throws DatosNoCorrectosException {
        super(nombre, dni, sexo);
        if(categoria < 1 || categoria > 10){ // Si la categoria esta fuera de 1 a 10 se lanza la exception
            throw new DatosNoCorrectosException("La categoría debe estar entre 1 y 10.");
        }else{
            this.categoria = categoria;
        }
        if(anyos < 0){ // Si los anyos son menores que cero se lanza la exception
            throw new DatosNoCorrectosException("Los años trabajados no pueden ser negativos.");
        }else{
            this.anyos = anyos;
        }
    }

    public Empleado(String nombre, String dni, String sexo) throws DatosNoCorrectosException{
        super(nombre, dni, sexo);
        categoria = 1;
        anyos = 0;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    public void incrAnyo(){
        anyos++;
    }

    public void imprime(){
        System.out.println("Nombre: "+getNombre()+", DNI: "+getDni()+", Sexo: "+getSexo()+", Categoria: "+categoria+", Anyos:"+anyos);
    }

    public int getAnyos(){
        return anyos;
    }

    public void setAnyos(int anyos) {
        this.anyos = anyos;
    }

}
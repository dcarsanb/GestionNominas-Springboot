package com.mycompany.model;

public class Empleado extends Persona{

    private int categoria;
    private int anyos;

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

}
package com.mycompany.command;

/**
 * Patrón Factory: según el valor del parámetro "opcion" devuelve el comando que toca.
 * Así el FrontController no necesita saber qué clases de comando existen.
 */
public class ComandoFactory {

    public static Comando crearComando(String opcion) {

        if (opcion == null) {
            return new ErrorComando("No se ha indicado ninguna opción.");
        }

        if (opcion.equals("listar")) {
            return new ListarComando();
        }
        if (opcion.equals("buscarForm")) {
            return new MostrarVistaComando("buscar");
        }
        if (opcion.equals("buscar")) {
            return new BuscarComando();
        }
        if (opcion.equals("salarioForm")) {
            return new MostrarVistaComando("salario");
        }
        if (opcion.equals("salario")) {
            return new SalarioComando();
        }
        if (opcion.equals("editarForm")) {
            return new EditarFormaComando();
        }
        if (opcion.equals("editar")) {
            return new EditarCommando();
        }

        return new ErrorComando("Opción no válida: " + opcion);
    }
}
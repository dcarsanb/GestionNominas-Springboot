package com.mycompany.command;

import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;

import com.mycompany.model.DatosNoCorrectosException;

/**
 * Patrón Command: cada acción de la aplicación (listar, buscar, editar...)
 * será una clase que implemente esta interfaz.
 * El método execute hace el trabajo y devuelve el nombre de la vista (la JSP) que se va a mostrar.
 */
public interface Comando {

    String execute(HttpServletRequest request) throws SQLException, DatosNoCorrectosException;

}
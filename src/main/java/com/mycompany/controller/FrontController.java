package com.mycompany.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mycompany.command.Comando;
import com.mycompany.command.ComandoFactory;
import com.mycompany.model.DatosNoCorrectosException;

/**
 * Patrón Front Controller: es el único servlet de la aplicación.
 * Todas las peticiones llegan aquí (/controlador?opcion=...).
 * Pide a la fábrica el comando que toca, lo ejecuta y reenvía a la JSP que devuelve.
 */
@WebServlet(name = "FrontController", urlPatterns = { "/controlador" })
public class FrontController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String opcion = request.getParameter("opcion");
        String vista;

        try {
            Comando comando = ComandoFactory.crearComando(opcion);
            vista = comando.execute(request);

        } catch (SQLException e) {
            request.setAttribute("mensaje", "Error de base de datos: " + e.getMessage());
            vista = "error";
        } catch (DatosNoCorrectosException e) {
            request.setAttribute("mensaje", e.getMessage());
            vista = "error";
        } catch (Exception e) {
            request.setAttribute("mensaje", "Error inesperado: " + e.getMessage());
            vista = "error";
        }

        // Las JSP están en WEB-INF/views, así que completamos la ruta
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/" + vista + ".jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
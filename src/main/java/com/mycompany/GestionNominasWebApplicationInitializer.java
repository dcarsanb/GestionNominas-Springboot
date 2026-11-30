package com.mycompany;

import javax.servlet.Filter;

import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import com.mycompany.business.GestionNominasBusinessConfig;
import com.mycompany.web.GestionNominasWebConfig;

/**
 * Patrón Front Controller: aquí se registra el DispatcherServlet de Spring,
 * que sustituye al antiguo FrontController (el servlet "/controlador").
 * Tomcat ejecuta esta clase automáticamente al arrancar (Servlet 3 + SpringServletContainerInitializer),
 * por lo que ya no hace falta declarar el servlet en web.xml.
 */
public class GestionNominasWebApplicationInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    /** Contexto general de la aplicación: servicios, repositorios, base de datos. */
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class<?>[] { GestionNominasBusinessConfig.class };
    }

    /** Contexto de la capa web: controladores, vistas, mensajes. */
    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class<?>[] { GestionNominasWebConfig.class };
    }

    /** El DispatcherServlet atiende todas las peticiones. */
    @Override
    protected String[] getServletMappings() {
        return new String[] { "/" };
    }

    /** Equivale al request.setCharacterEncoding("UTF-8") que hacía el FrontController. */
    @Override
    protected Filter[] getServletFilters() {
        return new Filter[] { new CharacterEncodingFilter("UTF-8", true) };
    }
}
package com.mycompany.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

/**
 * Configuración del contexto de la capa web (el que usa el DispatcherServlet).
 */
@Configuration
@ComponentScan
@EnableWebMvc
public class GestionNominasWebConfig implements WebMvcConfigurer {

    /** Textos de la aplicación (fmt:message) y mensajes de error de validación. */
    @Bean
    public ResourceBundleMessageSource messageSource() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasename("Messages");
        messageSource.setDefaultEncoding("UTF-8"); // para que se vean bien las tildes y la ñ
        return messageSource;
    }

    /**
     * Resuelve el nombre lógico de la vista a su JSP.
     * Por ejemplo, el controlador devuelve "listar" y se muestra /WEB-INF/views/listar.jsp.
     */
    @Bean
    public ViewResolver internalResourceViewResolver() {
        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
        viewResolver.setPrefix("/WEB-INF/views/");
        viewResolver.setSuffix(".jsp");
        return viewResolver;
    }

    /**
     * Como el DispatcherServlet atiende "/", también le llegarían las peticiones al CSS.
     * Con esto le decimos que /css/** se sirve directamente desde la carpeta webapp/css.
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/css/**").addResourceLocations("/css/");
    }
}
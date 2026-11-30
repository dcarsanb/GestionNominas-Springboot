package com.mycompany.business.exceptions;

public class DatosNoCorrectosException extends Exception {

    private static final long serialVersionUID = 1L;

    public DatosNoCorrectosException() {
    }

    public DatosNoCorrectosException(String message) {
        super(message);
    }

}
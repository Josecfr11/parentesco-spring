package com.pgadmin.pgadminconexion.exceptions.parentescos;

public class ParentescoNotFoundException extends RuntimeException {
    public ParentescoNotFoundException(String message) {
        super(message);
    }

    public ParentescoNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}

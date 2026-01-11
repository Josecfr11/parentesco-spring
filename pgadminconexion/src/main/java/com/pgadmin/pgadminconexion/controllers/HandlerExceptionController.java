package com.pgadmin.pgadminconexion.controllers;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.pgadmin.pgadminconexion.exceptions.parentescos.ParentescoNotFoundException;

@RestControllerAdvice
public class HandlerExceptionController {

    @ExceptionHandler(ParentescoNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> parentescoNotFoundException(Exception ex) {

        Map<String, Object> error = new HashMap<>();
        error.put("date", new Date());
        error.put("error", "el parentesco no existe!");
        error.put("message", ex.getMessage());
        error.put("status", HttpStatus.NOT_FOUND.value());
        return error;
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> formNotFoundException(Exception ex) {

        Map<String, Object> error = new HashMap<>();
        error.put("date", new Date());
        error.put("error", "No se mandó el formulario!");
        error.put("message", ex.getMessage());
        error.put("status", HttpStatus.BAD_REQUEST.value());
        return error;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> paramMissingException(Exception ex) {

        BindingResult result = ((BindException) ex).getBindingResult();

        // 2. Extraer los mensajes específicos (campo y mensaje)
        List<String> erroresDetallados = result.getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());

        // 3. Crear el objeto de respuesta
        Map<String, Object> error = new HashMap<>();
        error.put("date", new Date());
        error.put("error", "Error de Validación de Datos.");
        error.put("status", HttpStatus.BAD_REQUEST.value());
        
        // 4. Incluir los errores detallados en el cuerpo
        error.put("detalles", erroresDetallados); 
        
        return error;
    }
}

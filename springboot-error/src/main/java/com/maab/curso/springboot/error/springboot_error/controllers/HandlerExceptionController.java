package com.maab.curso.springboot.error.springboot_error.controllers;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.maab.curso.springboot.error.springboot_error.models.Error;

@RestControllerAdvice
public class HandlerExceptionController {

@ExceptionHandler(ArithmeticException.class) 
public ResponseEntity<Error> divisionByZero(Exception ex){

Error error = new Error();
error.setDate(new Date());
error.setError("Error división por cero");
error.setMessage(ex.getMessage());
error.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());

//return ResponseEntity.internalServerError().body(error);

return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(error);

}


@ExceptionHandler(NumberFormatException.class)
@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public Map<String,Object> numberFormatException(NumberFormatException ex){

Map<String,Object>error = new HashMap<>();
error.put("date",new Date());
error.put("error", "número inválido o incorrecto, no tiene formato de digito!");
error.put("message", ex.getMessage());
error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());

return error;
}


@ExceptionHandler(NoResourceFoundException.class)
public ResponseEntity <Error> notFoundEx(NoResourceFoundException e){

Error error = new Error();
error.setDate(new Date());
error.setError("Api Rest no encontrado");
error.setMessage(e.getMessage());
error.setStatus(HttpStatus.NOT_FOUND.value());
return ResponseEntity.status(404).body(error);

}


}

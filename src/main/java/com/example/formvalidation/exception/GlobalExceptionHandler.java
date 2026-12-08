package com.example.formvalidation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    //public String handleMethodArgumentNotValidException(MethodArgumentNotValidException ex)
    // {
    //   return ex.getMessage();
    // }

    public Map<String,String> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex)
    {

        //return ex.getMessage//we will get MethodArgumentNotValidException
        Map<String,String> errors=new HashMap<>();

//        ex.getBindingResult().getFieldErrors().forEach(error->
//        {
//            errors.put(error.getField(),error.getDefaultMessage());// here we will get proper field name and the error message
//        });

      List<FieldError> fieldErrors= ex.getBindingResult().getFieldErrors();
      for(FieldError fe:fieldErrors)
      {
         errors.put(fe.getField(), fe.getDefaultMessage());
      }

        return errors;
    }

}

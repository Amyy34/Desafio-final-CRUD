package br.com.amy.desafio_final_crud.exceptions;

import java.time.LocalDateTime;

public class ExceptionResponseBuilder {
    public static ExceptionResponse build(String message, int status) {
        ExceptionResponse response = new ExceptionResponse();
        response.setMessage(message);
        response.setStatus(status);
        response.setTimestamp(LocalDateTime.now());
        return response;
    }
}

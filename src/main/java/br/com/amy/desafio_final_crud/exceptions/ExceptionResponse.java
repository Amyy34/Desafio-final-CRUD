package br.com.amy.desafio_final_crud.exceptions;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ExceptionResponse {

    private String message;
    private int status;
    private LocalDateTime timestamp;
}
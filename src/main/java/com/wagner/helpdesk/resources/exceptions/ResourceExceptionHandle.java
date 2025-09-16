package com.wagner.helpdesk.resources.exceptions;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.wagner.helpdesk.service.exceptions.DataIntegrityViolationException;
import com.wagner.helpdesk.service.exceptions.ObjectNotFoundException;

/**
 * Manipulador global de exceções para a aplicação.
 *
 * <p>
 * Esta classe centraliza o tratamento de exceções lançadas pelos controladores REST,
 * garantindo respostas consistentes em formato JSON para o cliente.
 * </p>
 *
 * <p>
 * A anotação {@link ControllerAdvice} permite que os métodos desta classe capturem exceções
 * de qualquer controlador da aplicação.
 * </p>
 */
@ControllerAdvice
public class ResourceExceptionHandle {

    /**
     * Trata exceções do tipo {@link ObjectNotFoundException}.
     *
     * <p>
     * Quando uma entidade não é encontrada (ex.: um ID inexistente), retorna um
     * {@link StandardError} com status 404.
     * </p>
     *
     * @param ex      exceção capturada
     * @param request requisição HTTP original
     * @return {@link ResponseEntity} com status 404 e corpo {@link StandardError}
     */
    @ExceptionHandler(ObjectNotFoundException.class)
    public ResponseEntity<StandardError> objectNotFoundException(ObjectNotFoundException ex,
            HttpServletRequest request) {

        StandardError error = new StandardError(
                System.currentTimeMillis(),
                HttpStatus.NOT_FOUND.value(),
                "Object Not Found",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Trata exceções do tipo {@link DataIntegrityViolationException}.
     *
     * <p>
     * Quando há violação de integridade de dados (ex.: CPF ou email duplicado),
     * retorna um {@link StandardError} com status 400.
     * </p>
     *
     * @param ex      exceção capturada
     * @param request requisição HTTP original
     * @return {@link ResponseEntity} com status 400 e corpo {@link StandardError}
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<StandardError> dataIntegrityViolationException(DataIntegrityViolationException ex,
            HttpServletRequest request) {

        StandardError error = new StandardError(
                System.currentTimeMillis(),
                HttpStatus.BAD_REQUEST.value(),
                "Data Violation",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Trata exceções do tipo {@link MethodArgumentNotValidException}.
     *
     * <p>
     * Captura erros de validação de campos (anotações {@link javax.validation} em DTOs)
     * e retorna detalhes sobre cada campo inválido.
     * </p>
     *
     * @param ex      exceção capturada
     * @param request requisição HTTP original
     * @return {@link ResponseEntity} com status 400 e corpo {@link ValidationError}
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<StandardError> ValidationErrors(MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        ValidationError errors = new ValidationError(
                System.currentTimeMillis(),
                HttpStatus.BAD_REQUEST.value(),
                "Fields Validation Error",
                "Erro na validação dos campos",
                request.getRequestURI()
        );

        // Adiciona cada erro de campo à lista de erros detalhados
        for (FieldError x : ex.getBindingResult().getFieldErrors()) {
            errors.addErrors(x.getField(), x.getDefaultMessage());
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}

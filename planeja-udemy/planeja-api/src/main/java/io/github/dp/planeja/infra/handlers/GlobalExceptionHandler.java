package io.github.dp.planeja.infra.handlers;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.github.dp.planeja.common.exceptions.RegistroNaoEncontradoException;
import io.github.dp.planeja.common.exceptions.ValidationException;
import io.github.dp.planeja.common.validation.CampoInvalido;

//spring define como um handler global de excecoes, para tratar todas as excecoes da aplicacao
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(ValidationException.class)
  public ResponseEntity<?> handleValidationException(ValidationException e) {
    var status = HttpStatus.UNPROCESSABLE_CONTENT; // 422
    var body = Map.of(
        "timestamp", LocalDateTime.now(),
        "status", status.value(),
        "error", e.getMessage(),
        "camposInvalidos", e.getCamposInvalidos());

    return ResponseEntity.status(status).body(body);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
    var camposInvalidos = e.getFieldErrors()
        .stream()
        .map(fe -> new CampoInvalido(
            fe.getField(),
            fe.getDefaultMessage()))
        .toList();
    var status = HttpStatus.UNPROCESSABLE_CONTENT; // 422
    var body = Map.of(
        "timestamp", LocalDateTime.now(),
        "status", status.value(),
        "error", e.getMessage(),
        "camposInvalidos", camposInvalidos);

    return ResponseEntity.status(status).body(body);
  }

  @ExceptionHandler(RegistroNaoEncontradoException.class)
  public ResponseEntity<?> handleRegistroNaoEncontradoException(RegistroNaoEncontradoException e) {
    return ResponseEntity
        .status(HttpStatus.NOT_FOUND)
        .body(
            Map.of(
                "timestamp", LocalDateTime.now(),
                "status", HttpStatus.NOT_FOUND,
                "error", e.getMessage(),
                "message", e.getMessage()));
  }

}

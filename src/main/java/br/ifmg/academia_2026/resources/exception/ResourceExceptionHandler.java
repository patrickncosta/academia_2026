package br.ifmg.academia_2026.resources.exception;

import br.ifmg.academia_2026.service.exception.CpfJaCadastrado;
import br.ifmg.academia_2026.service.exception.EmailJaCadastrado;
import br.ifmg.academia_2026.service.exception.ErroNoBancoDeDados;
import br.ifmg.academia_2026.service.exception.NegocioException;
import br.ifmg.academia_2026.service.exception.RegistroNaoEncontrado;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class ResourceExceptionHandler {

    @ExceptionHandler(RegistroNaoEncontrado.class)
    public ResponseEntity<StandartError> entityNotFound(RegistroNaoEncontrado e, HttpServletRequest req) {
        StandartError error = new StandartError(Instant.now(), HttpStatus.NOT_FOUND.value(),
                "Registro nao encontrado", e.getMessage(), req.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler({ErroNoBancoDeDados.class, NegocioException.class, EmailJaCadastrado.class, CpfJaCadastrado.class})
    public ResponseEntity<StandartError> badRequest(RuntimeException e, HttpServletRequest req) {
        StandartError error = new StandartError(Instant.now(), HttpStatus.BAD_REQUEST.value(),
                "Erro de regra de negocio", e.getMessage(), req.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<StandartError> methodArgumentNotValidException(MethodArgumentNotValidException e, HttpServletRequest req) {
        ValidationError error = new ValidationError(Instant.now(), HttpStatus.UNPROCESSABLE_ENTITY.value(),
                "Erro de validacao", e.getMessage(), req.getRequestURI());

        for (FieldError field : e.getBindingResult().getFieldErrors()) {
            error.addFieldMessage(new FieldMessage(field.getField(), field.getDefaultMessage()));
        }

        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler({BadCredentialsException.class, AuthenticationException.class, JwtException.class})
    public ResponseEntity<StandartError> authentication(Exception e, HttpServletRequest req) {
        StandartError error = new StandartError(Instant.now(), HttpStatus.UNAUTHORIZED.value(),
                "Erro de autenticacao", e.getMessage(), req.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<StandartError> generic(Exception e, HttpServletRequest req) {
        StandartError error = new StandartError(Instant.now(), HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Erro inesperado", e.getMessage(), req.getRequestURI());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}

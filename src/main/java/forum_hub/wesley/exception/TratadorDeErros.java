package forum_hub.wesley.exception;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

/**
 * Handler global e único de exceções da aplicação.
 * Todas as exceções são tratadas aqui e retornadas no formato padronizado
 * {@link ErrorResponse}.
 */
@RestControllerAdvice
public class TratadorDeErros {

    // ======================== 404 - NOT FOUND ========================

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> tratarRecursoNaoEncontrado(ResourceNotFoundException ex, WebRequest request) {
        return buildErrorResponse(HttpStatus.NOT_FOUND, "Recurso não encontrado", ex.getMessage(), request);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> tratarEntidadeNaoEncontrada(EntityNotFoundException ex, WebRequest request) {
        return buildErrorResponse(HttpStatus.NOT_FOUND, "Recurso não encontrado", ex.getMessage(), request);
    }

    // ======================== 400 - BAD REQUEST ========================

    @ExceptionHandler(ValidacaoException.class)
    public ResponseEntity<ErrorResponse> tratarErroValidacao(ValidacaoException ex, WebRequest request) {
        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Erro de validação", ex.getMessage(), request);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> tratarErroArgumentoInvalido(MethodArgumentNotValidException ex,
            WebRequest request) {
        String mensagem = ex.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("; "));

        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Erro de validação", mensagem, request);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> tratarErroLeitura(HttpMessageNotReadableException ex, WebRequest request) {
        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Requisição mal formatada",
                "O corpo da requisição é inválido ou está mal formatado.", request);
    }

    // ======================== 401 - UNAUTHORIZED ========================

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> tratarCredenciaisInvalidas(BadCredentialsException ex, WebRequest request) {
        return buildErrorResponse(HttpStatus.UNAUTHORIZED, "Não autorizado", "Credenciais inválidas.", request);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> tratarFalhaAutenticacao(AuthenticationException ex, WebRequest request) {
        return buildErrorResponse(HttpStatus.UNAUTHORIZED, "Não autorizado", "Falha na autenticação.", request);
    }

    // ======================== 403 - FORBIDDEN ========================

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> tratarAcessoNegado(AccessDeniedException ex, WebRequest request) {
        return buildErrorResponse(HttpStatus.FORBIDDEN, "Acesso negado",
                "Você não tem permissão para acessar este recurso.", request);
    }

    // ======================== 500 - INTERNAL SERVER ERROR ========================

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> tratarErroInterno(Exception ex, WebRequest request) {
        ex.printStackTrace();
        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno",
                "Ocorreu um erro inesperado no servidor. Tente novamente mais tarde.", request);
    }

    // ======================== MÉTODO AUXILIAR ========================

    private ResponseEntity<ErrorResponse> buildErrorResponse(HttpStatus status, String error, String message,
            WebRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                error,
                message,
                request.getDescription(false).replace("uri=", ""));
        return new ResponseEntity<>(errorResponse, status);
    }
}

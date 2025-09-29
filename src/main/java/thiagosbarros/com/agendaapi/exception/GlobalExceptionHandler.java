package thiagosbarros.com.agendaapi.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiError> handleNotFoundException(NotFoundException e, HttpServletRequest req) {
        ApiError body = new ApiError(Instant.now(),404, "Not Found", e.getMessage(), req.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationException(MethodArgumentNotValidException e, HttpServletRequest req) {
        String msg =  e.getBindingResult().getFieldErrors().stream()
                .map(f-> f.getField()+": "+ f.getDefaultMessage())
                .findFirst().orElse("Invalid value");

        ApiError body = new ApiError(Instant.now(),400, "Bad Request", msg, req.getRequestURI());
        return ResponseEntity.badRequest().body(body);
    }
}

package orden.exception;


import orden.exception.dto.ErrorDTO;
import orden.exception.validation.InsufficientStockException;
import orden.exception.validation.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;
import java.util.stream.Collectors;


@ControllerAdvice
public class GlobalExceptionHandler {
    // Manejo de validaciones de DTO
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> handleValidationExceptions(MethodArgumentNotValidException ex) {
        List<String> errores = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .collect(Collectors.toList());
        return new ResponseEntity<>(new ErrorDTO(errores), HttpStatus.BAD_REQUEST);
    }

    // Producto no encontrado
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleProductNotFound(ProductNotFoundException ex) {
        return new ResponseEntity<>(new ErrorDTO(List.of(ex.getMessage())), HttpStatus.NOT_FOUND);
    }

    // Stock insuficiente
    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<ErrorDTO> handleInsufficientStock(InsufficientStockException ex) {
        return new ResponseEntity<>(new ErrorDTO(List.of(ex.getMessage())), HttpStatus.BAD_REQUEST);
    }

    // Error genérico
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorDTO> handleGenericException(Exception ex) {
//        return new ResponseEntity<>(new ErrorDTO(List.of("Ocurrió un error interno. Intente más tarde.")),
//                HttpStatus.INTERNAL_SERVER_ERROR);
//    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> handleGenericException(Exception ex) {
        ex.printStackTrace();
        return new ResponseEntity<>(new ErrorDTO(List.of("Error interno: " + ex.getMessage())),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

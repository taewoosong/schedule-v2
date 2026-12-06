package schedule.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationException(MethodArgumentNotValidException e){
        Map<String,String> map = new HashMap<>();
        for(FieldError fieldError : e.getBindingResult().getFieldErrors()){
            map.put(fieldError.getField(),fieldError.getDefaultMessage());

        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(map);
    }

    @ExceptionHandler(ServiceException.class)
    public ResponseEntity<Map<String,String>> handleServiceException(ServiceException e){
        Map<String,String> map = new HashMap<>();
        map.put("message",e.getMessage());
        return ResponseEntity.status(e.getStatus()).body(map);
    }
}

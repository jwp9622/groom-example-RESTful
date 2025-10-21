package com.example.restful.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handlerGlobalExceptionHandler(MethodArgumentNotValidException ex){
        HashMap<String, Object> map = new HashMap<>();

        for( FieldError fieldError : ex.getBindingResult().getFieldErrors()){
            map.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(map);
    }

    @ExceptionHandler(HandlerPostNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handlePostNotFound(HandlerPostNotFoundException ex){
        Map<String, Object> error = new HashMap<>();
        error.put("status", HttpStatus.NOT_FOUND.value());
        error.put("error", "Not Found---");
        error.put("message", ex.getMessage());
        error.put("timestamp", LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    //400 Bad Request 임의 예외처리
    @ExceptionHandler(CustomValidationException.class)
    public ResponseEntity<Map<String, Object>> handlerCustomValidationException(CustomValidationException ex,
                                                                          HttpServletRequest req){
        Map<String, Object> error = new HashMap<>();
        error.put("status", HttpStatus.BAD_REQUEST.value());
        error.put("error", HttpStatus.BAD_REQUEST.name());
        error.put("message", ex.getMessage());
        error.put("timestamp", LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);

    }
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleMethodArgumentNotValidException
		(MethodArgumentNotValidException ex){

		HashMap<String, String> errors = new HashMap<>();
		for(FieldError fieldError : ex.getBindingResult().getFieldErrors()){
			//System.out.println(fieldError.getField()+"___"+fieldError.getDefaultMessage());
			errors.put(fieldError.getField(), fieldError.getDefaultMessage());
		}

		HashMap<String, Object> result = new HashMap<>();
		result.put("success", false);
		result.put("error",HttpStatus.BAD_REQUEST);
		result.put("data",errors);
		// return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
	}

}

package com.expensehub;
import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
@RestControllerAdvice
public class ApiErrors {
 private ResponseEntity<?> error(int status,String message,Map<String,String> errors){return ResponseEntity.status(status).body(Map.of("status",status,"message",message,"errors",errors));}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<?> validation(MethodArgumentNotValidException e){Map<String,String> fields=new LinkedHashMap<>();e.getBindingResult().getFieldErrors().forEach(f->fields.put(f.getField(),f.getDefaultMessage()));return error(400,"Validation failed",fields);}
 @ExceptionHandler(ResponseStatusException.class) public ResponseEntity<?> status(ResponseStatusException e){return error(e.getStatusCode().value(),Objects.toString(e.getReason(),"Request failed"),Map.of());}
 @ExceptionHandler(DataIntegrityViolationException.class) public ResponseEntity<?> conflict(){return error(409,"Data conflict",Map.of());}
 @ExceptionHandler(HttpMessageNotReadableException.class) public ResponseEntity<?> malformed(){return error(400,"Invalid request body",Map.of());}
}

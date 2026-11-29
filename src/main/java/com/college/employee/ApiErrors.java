package com.college.employee;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.*;
import jakarta.validation.ConstraintViolationException;
import java.util.*;
@RestControllerAdvice
public class ApiErrors {
 private Map<String,Object> body(int status,String message,Map<String,String> errors){return Map.of("status",status,"message",message,"errors",errors);}
 @ExceptionHandler(MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
 public Map<String,Object> invalid(MethodArgumentNotValidException e){Map<String,String> fields=new LinkedHashMap<>();e.getBindingResult().getFieldErrors().forEach(f->fields.putIfAbsent(f.getField(),Objects.toString(f.getDefaultMessage(),"Invalid value")));return body(400,String.join("; ",fields.entrySet().stream().map(x->x.getKey()+": "+x.getValue()).toList()),fields);}
 @ExceptionHandler({MissingServletRequestParameterException.class,MethodArgumentTypeMismatchException.class,HttpMessageNotReadableException.class,ConstraintViolationException.class}) @ResponseStatus(HttpStatus.BAD_REQUEST)
 public Map<String,Object> bad(Exception e){return body(400,"Invalid or missing request value. Check field types and required parameters.",Map.of());}
 @ExceptionHandler(ResponseStatusException.class) public ResponseEntity<Map<String,Object>> status(ResponseStatusException e){return ResponseEntity.status(e.getStatusCode()).body(body(e.getStatusCode().value(),Objects.toString(e.getReason(),"Request failed"),Map.of()));}
}

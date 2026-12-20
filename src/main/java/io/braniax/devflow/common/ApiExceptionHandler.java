package io.braniax.devflow.common;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class)
 ProblemDetail notFound(ResourceNotFoundException ex){return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,ex.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class)
 ProblemDetail validation(MethodArgumentNotValidException ex){
  var detail=ProblemDetail.forStatus(HttpStatus.BAD_REQUEST); detail.setTitle("Validation failed");
  detail.setDetail(ex.getBindingResult().getFieldErrors().stream().map(e->e.getField()+": "+e.getDefaultMessage()).distinct().reduce((a,b)->a+"; "+b).orElse("Invalid request"));
  return detail;
 }
}
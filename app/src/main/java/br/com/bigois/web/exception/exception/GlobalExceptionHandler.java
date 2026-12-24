package br.com.bigois.web.exception.exception;

import org.json.JSONObject;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
class GlobalExceptionHandler {
	@ExceptionHandler(MethodArgumentNotValidException.class)
	ResponseEntity<ValidationError> handleValidation(MethodArgumentNotValidException exception) {
		List<FieldProblem> details = exception.getBindingResult().getFieldErrors().stream()
				.map(error -> new FieldProblem(error.getField(), error.getDefaultMessage()))
				.toList();
		return ResponseEntity.badRequest().body(new ValidationError("Request validation failed", details));
	}

	@ExceptionHandler(Exception.class)
	ResponseEntity<String> handleException(Exception exception) {
		JSONObject res = new JSONObject().put("message", exception.getMessage());
		return ResponseEntity.badRequest().contentType(MediaType.APPLICATION_JSON).body(res.toString());
	}

	private record ValidationError(String message, List<FieldProblem> details) {
	}

	private record FieldProblem(String field, String message) {
	}
}

package br.com.bigois.web.exception.controller;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.json.JSONObject;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = ApiRoutes.EXCEPTIONS_V1, produces = MediaType.APPLICATION_JSON_VALUE)
class ExceptionController {
	@GetMapping(path = "/ok", produces = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<String> getOK() {
		JSONObject res = new JSONObject().put("message", "OK");
		return ResponseEntity.ok(res.toString());
	}

	@GetMapping(path = "/entityNotFound", produces = MediaType.APPLICATION_JSON_VALUE)
	void throwEntityNotFoundException() {
		JSONObject res = new JSONObject();
		res.put("message", "Entity found");
		throw new EntityNotFoundException("Entity not found");
	}

	@PostMapping(path = "/validate", consumes = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<Void> validateOrder(@Valid @RequestBody OrderRequest request) {
		return ResponseEntity.noContent().build();
	}

	private record OrderRequest(
			@NotBlank String product,
			@Positive int quantity
	) {
	}
}

package br.com.bigois.exception;

class UnauthorizedAccessException extends RuntimeException {
	UnauthorizedAccessException(String message) {
		super(message);
	}
}

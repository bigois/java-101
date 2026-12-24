package br.com.bigois.jpa.orderintegrity;

class OrderIntegrityViolationException extends RuntimeException {
	OrderIntegrityViolationException(Throwable cause) {
		super("Order reference already exists", cause);
	}
}

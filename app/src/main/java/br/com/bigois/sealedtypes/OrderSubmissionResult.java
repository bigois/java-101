package br.com.bigois.sealedtypes;

sealed interface OrderSubmissionResult permits OrderSubmissionResult.Accepted, OrderSubmissionResult.Denied {
	record Accepted(long orderId) implements OrderSubmissionResult {
	}

	record Denied(String reason) implements OrderSubmissionResult {
	}
}

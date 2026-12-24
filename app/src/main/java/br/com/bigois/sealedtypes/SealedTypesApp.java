package br.com.bigois.sealedtypes;

import br.com.bigois.sealedtypes.OrderSubmissionResult.Accepted;
import br.com.bigois.sealedtypes.OrderSubmissionResult.Denied;

import java.util.List;
import java.util.Objects;

class SealedTypesApp {
	private SealedTypesApp() {
	}

	public static void main(String[] args) {
		List<OrderSubmissionResult> results = List.of(new Accepted(42), new Denied("Out of stock"));
		for (OrderSubmissionResult result : results) {
			System.out.println("instanceof: " + formatWithInstanceof(result));
			System.out.println("switch: " + formatWithSwitch(result));
		}
	}

	private static String formatWithInstanceof(OrderSubmissionResult result) {
		Objects.requireNonNull(result);
		if (result instanceof Accepted accepted) {
			return "Order " + accepted.orderId() + " accepted";
		}
		if (result instanceof Denied denied) {
			return "Order denied: " + denied.reason();
		}
		throw new IllegalStateException("Unsupported order submission result: " + result.getClass().getSimpleName());
	}

	private static String formatWithSwitch(OrderSubmissionResult result) {
		return switch (result) {
			case Accepted accepted -> "Order " + accepted.orderId() + " accepted";
			case Denied denied -> "Order denied: " + denied.reason();
		};
	}
}

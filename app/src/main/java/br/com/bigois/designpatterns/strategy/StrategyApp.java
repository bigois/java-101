package br.com.bigois.designpatterns.strategy;

import br.com.bigois.designpatterns.strategy.simple.PaymentCalculator;
import br.com.bigois.designpatterns.strategy.simple.strategy.CreditCardPayment;
import br.com.bigois.designpatterns.strategy.simple.strategy.PixPayment;
import br.com.bigois.designpatterns.strategy.staticregistry.FreightCalculator;
import br.com.bigois.designpatterns.strategy.staticregistry.domain.FreightType;

import java.math.BigDecimal;

class StrategyApp {
	private StrategyApp() {
	}

	public static void main(String[] args) {
		showSimpleStrategy();
		showStaticStrategy();
	}

	private static void showSimpleStrategy() {
		BigDecimal amount = new BigDecimal("100.00");
		PaymentCalculator pix = new PaymentCalculator(new PixPayment());
		PaymentCalculator creditCard = new PaymentCalculator(new CreditCardPayment());

		System.out.println("Pix total: " + pix.calculate(amount));
		System.out.println("Credit card total: " + creditCard.calculate(amount));
	}

	private static void showStaticStrategy() {
		BigDecimal weightInKg = new BigDecimal("2.5");
		FreightCalculator calculator = new FreightCalculator();

		System.out.println("Standard freight: " + calculator.calculate(FreightType.STANDARD, weightInKg));
		System.out.println("Express freight: " + calculator.calculate(FreightType.EXPRESS, weightInKg));
	}
}

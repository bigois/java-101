package br.com.bigois.interfaces.staticmethod;

class BrazilianPerson implements Greeting {
	@Override
	public String sayHello(String phrase) {
		return "Olá! " + phrase;
	}
}

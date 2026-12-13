package br.com.bigois.interfaces.staticmethod;

class AmericanPerson implements Greeting {
	@Override
	public String sayHello(String phrase) {
		return "Hello! " + phrase;
	}
}

package br.com.bigois.interfaces.staticmethod;

interface Greeting {
	static Greeting silence() {
		return phrase -> "...";
	}

	String sayHello(String phrase);
}

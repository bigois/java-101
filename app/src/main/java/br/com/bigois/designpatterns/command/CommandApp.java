package br.com.bigois.designpatterns.command;

import br.com.bigois.designpatterns.command.client.MenuClient;

class CommandApp {
	private CommandApp() {
	}

	public static void main(String[] args) {
		try (MenuClient menu = new MenuClient()) {
			menu.run();
		}
	}
}

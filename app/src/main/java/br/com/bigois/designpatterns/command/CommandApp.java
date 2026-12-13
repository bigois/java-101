package br.com.bigois.designpatterns.command;

import br.com.bigois.designpatterns.command.client.MenuClient;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
class CommandApp {
	public static void main(String[] args) {
		try (MenuClient menu = new MenuClient()) {
			menu.run();
		}
	}
}

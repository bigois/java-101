package br.com.bigois.jpa.hibernate;

import br.com.bigois.jpa.hibernate.demo.BookStoreDemo;
import br.com.bigois.jpa.hibernate.demo.OrderDemo;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
class HibernateApp {
	public static void main(String[] args) {
		BookStoreDemo.run();
		OrderDemo.run();
	}
}

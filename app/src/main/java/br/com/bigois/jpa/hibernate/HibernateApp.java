package br.com.bigois.jpa.hibernate;

import br.com.bigois.jpa.hibernate.demo.BookStoreDemo;
import br.com.bigois.jpa.hibernate.demo.OrderDemo;

public class HibernateApp {
	public static void main(String[] args) {
		BookStoreDemo.run();
		OrderDemo.run();
	}
}

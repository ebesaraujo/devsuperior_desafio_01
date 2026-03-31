package com.pactualtec;

import com.pactualtec.entities.Order;
import com.pactualtec.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AulaApplication implements CommandLineRunner {

	@Autowired
	private OrderService orderService;

	public static void main(String[] args) {
		SpringApplication.run(AulaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Order order = new Order(1034, 150, 20.0);
		System.out.printf("Pedido código: %d %n", order.getCode());
		System.out.printf("Valor total: R$ %.2f %n", orderService.total(order));

		Order order2 = new Order(2282, 800, 10.0);
		System.out.printf("Pedido código: %d %n", order2.getCode());
		System.out.printf("Valor total: R$ %.2f %n", orderService.total(order2));

		Order order3 = new Order(1309, 95.90, 0.0);
		System.out.printf("Pedido código: %d %n", order3.getCode());
		System.out.printf("Valor total: R$ %.2f %n", orderService.total(order3));
	}
}

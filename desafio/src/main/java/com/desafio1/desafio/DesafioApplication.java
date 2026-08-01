package com.desafio1.desafio;

import com.desafio1.desafio.entities.Order;
import com.desafio1.desafio.service.OrderService;
import com.desafio1.desafio.service.ShippingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Locale;
import java.util.Scanner;


@SpringBootApplication
@ComponentScan({"com.desafio1"})
public class DesafioApplication implements CommandLineRunner {

	@Autowired
	ShippingService shippingService = new ShippingService();
	@Autowired
	OrderService orderService = new OrderService();

	public static void main(String[] args) {
		SpringApplication.run(DesafioApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);


		System.out.println("Digite o código: ");
		Integer code = sc.nextInt();
		System.out.println("Digite o valor: ");
		Double basic = sc.nextDouble();
		System.out.println("Digite o desconto: ");
		Double discount = sc.nextDouble();

		Order order = new Order(code, basic, discount);

		shippingService.shipment(order);
		orderService.total(order);

		System.out.printf("Pedido códido %d\n", order.getCode());
		System.out.printf("Valor total: R$ %.2f\n", orderService.total(order));

		sc.close();
	}
}

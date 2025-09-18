package com.lucaaodev.desafioUmPedido;

import com.lucaaodev.desafioUmPedido.entities.Order;
import com.lucaaodev.desafioUmPedido.services.ShippingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.lucaaodev.desafioUmPedido.services.OrderService;

@SpringBootApplication
public class DesafioUmPedidoApplication implements CommandLineRunner {

    @Autowired
    private OrderService orderService;

	public static void main(String[] args) {
		SpringApplication.run(DesafioUmPedidoApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {

        Order order = new Order(1034,150.0,20);

        System.out.println("Pedido código:  "+order.getCode());
        System.out.println("Valor total: " +orderService.total(order));

    }
}

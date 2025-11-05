package com.testkafka.orderservice.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.testkafka.base_service.dto.Order;
import com.testkafka.base_service.dto.OrderEvent;
import com.testkafka.orderservice.kafka.OrderProducer;

@RestController
@RequestMapping("/api/v1")
public class OrderController {
	
	
	private OrderProducer orderProducer;
	
	public OrderController(OrderProducer orderProducer) {
		this.orderProducer = orderProducer;
	}
	
	
	@PostMapping("/orders")
	public String placeOrder(@RequestBody Order order) {
		order.setOrderId(UUID.randomUUID().toString());
		
		OrderEvent orderEvent = new OrderEvent();
		orderEvent.setMessage("Order status is pending state");
		orderEvent.setOrder(order);
		orderEvent.setStatus("PENDING");
		
		orderProducer.sendMessage(orderEvent);
		
		return "order placed sucessfully";
		
	}
}

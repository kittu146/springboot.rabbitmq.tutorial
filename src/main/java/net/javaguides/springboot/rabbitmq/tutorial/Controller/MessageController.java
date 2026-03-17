package net.javaguides.springboot.rabbitmq.tutorial.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import net.javaguides.springboot.rabbitmq.tutorial.publisher.RabbitMQProducer;

@RequestMapping("/api/v1")
@RestController
public class MessageController {

	
	private RabbitMQProducer rabbitMqProducer;

	public MessageController(RabbitMQProducer rabbitMqProducer) {
		this.rabbitMqProducer = rabbitMqProducer;
	}
	@GetMapping("/publish")
	public ResponseEntity<String> sendMessage(@RequestParam("message") String  message)
	{
		rabbitMqProducer.sendMessage(message);
		return ResponseEntity.ok("Message Sent to RabbitMq");
	}
		
}

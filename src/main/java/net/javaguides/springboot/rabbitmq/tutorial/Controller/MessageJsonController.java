package net.javaguides.springboot.rabbitmq.tutorial.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.javaguides.springboot.rabbitmq.tutorial.dto.User;
import net.javaguides.springboot.rabbitmq.tutorial.publisher.RabbitMQJsonProducer;

@RequestMapping("/api/v1")
@RestController
public class MessageJsonController {
	private RabbitMQJsonProducer rabbitMQJsonProducer;

	public MessageJsonController(RabbitMQJsonProducer rabbitMQJsonProducer) {
		this.rabbitMQJsonProducer = rabbitMQJsonProducer;
	}
	@PostMapping("/publish")
	public ResponseEntity<String> sendJsonMessage(@RequestBody User user)
	{
		rabbitMQJsonProducer.sendJsonMessage(user);
		return ResponseEntity.ok("Message Sent to RabbitMq");
	}
		

}

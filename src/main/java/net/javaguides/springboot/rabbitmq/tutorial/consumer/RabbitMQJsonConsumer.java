package net.javaguides.springboot.rabbitmq.tutorial.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;

import net.javaguides.springboot.rabbitmq.tutorial.dto.User;
import net.javaguides.springboot.rabbitmq.tutorial.publisher.RabbitMQJsonProducer;

public class RabbitMQJsonConsumer {

	private static final Logger LOGGER=LoggerFactory.getLogger(RabbitMQJsonProducer.class);
	@RabbitListener(queues="${rabbit.queue.json.name")
	public void consumeJsonMessage(User user)
	{
		LOGGER.info(String.format("Message Received json Message ->",user.toString()));
	}
}

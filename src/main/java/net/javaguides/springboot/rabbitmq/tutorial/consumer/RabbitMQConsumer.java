package net.javaguides.springboot.rabbitmq.tutorial.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;

import net.javaguides.springboot.rabbitmq.tutorial.publisher.RabbitMQProducer;

public class RabbitMQConsumer {

	private static final Logger LOGGER=LoggerFactory.getLogger(RabbitMQProducer.class);
	@RabbitListener(queues="${rabbit.queue.name")
	public void consume(String message)
	{
		LOGGER.info(String.format("Message Received->",message));
	}
}

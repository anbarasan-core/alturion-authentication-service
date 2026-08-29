package com.alturion.authentication.kafka;

import com.alturion.authentication.event.UserRegisteredEvent;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

@Component
public class UserRegisteredEventProducer {

	private final KafkaTemplate<String, UserRegisteredEvent> kafkaTemplate;
	private final String userRegisteredTopic;

	public UserRegisteredEventProducer(KafkaTemplate<String, UserRegisteredEvent> kafkaTemplate,
									   @Value("${app.kafka.topic.user-registered}") String userRegisteredTopic) {
		this.kafkaTemplate = kafkaTemplate;
		this.userRegisteredTopic = userRegisteredTopic;
	}

	public CompletableFuture<SendResult<String, UserRegisteredEvent>> publishUserRegisteredEvent(
			UserRegisteredEvent event) {
		return kafkaTemplate.send(userRegisteredTopic, event.getUserId().toString(), event);
	}
}

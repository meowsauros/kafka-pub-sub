package com.catzilla.kp.producer;

import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class QuickStartP {

	private final KafkaTemplate<String, byte[]> kafkaTemplate;
	
	public QuickStartP(KafkaTemplate<String, byte[]> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}
	
	public void publish(@DefaultValue("quickstart-events") String topic, String data) {
		kafkaTemplate.send(topic, data.getBytes());
	}
}

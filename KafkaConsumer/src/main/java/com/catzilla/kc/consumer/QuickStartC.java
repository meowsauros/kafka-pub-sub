package com.catzilla.kc.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class QuickStartC {

	@KafkaListener(topics ="quickstart-events", groupId = "catzilla")
	public void consume(byte[] message) {
		System.out.println("Consumed Message:" + message);
	}
}

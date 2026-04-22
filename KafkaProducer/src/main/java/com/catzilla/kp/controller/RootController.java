package com.catzilla.kp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.catzilla.kp.producer.QuickStartP;

@RestController(value = "/")
public class RootController {

	@Autowired
	QuickStartP quickStartP;
	
	@GetMapping(value = "/invokeTopic/{data}")
	public void invokeTopic(@PathVariable String data ) {
		System.out.println("Invoke topic");
		quickStartP.publish("quickstart-events", data);
	}
}

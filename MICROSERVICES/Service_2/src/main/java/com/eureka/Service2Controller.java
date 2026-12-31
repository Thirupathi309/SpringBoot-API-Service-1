package com.eureka;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/services")

public class Service2Controller {

	@GetMapping("/response/{data}")
	public String response(@PathVariable String data) {
		return data;
	}
}
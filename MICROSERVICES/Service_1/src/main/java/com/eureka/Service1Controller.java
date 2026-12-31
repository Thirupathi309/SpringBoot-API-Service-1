package com.eureka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")

public class Service1Controller {

	@Autowired
	private RestTemplate restTemplate;

	@GetMapping("/getDetails/{data}")
	public String getDetails(@PathVariable String data) {

		String url = "http://SERVICEB/services/response/{data}";

		return restTemplate.getForObject(url, String.class, data);
	} 
}


package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestControll {

	@GetMapping("/hello")
	public String helloWorld() {
		System.out.print("================1111===");
		return "Hello World!";
	}
}

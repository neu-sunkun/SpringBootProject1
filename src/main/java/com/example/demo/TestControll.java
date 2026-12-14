package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestControll {

	@RequestMapping("/hello")
	public String helloWorld() {
		System.out.print("================1111===");
		return "Hello World!";
	}
}

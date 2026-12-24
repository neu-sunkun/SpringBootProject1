package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestControll {

	@GetMapping("/hello")
	public String helloWorld() {
		// AAAAAAAAA
		return "Hello World!";
	}
}

public String getCustomer(String id) {

    String sql =
        "SELECT * FROM customer WHERE id=" + id;

    return sql;
}

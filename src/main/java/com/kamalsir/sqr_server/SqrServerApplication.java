package com.kamalsir.sqr_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@SpringBootApplication
@RestController
@CrossOrigin(origins="*")
public class SqrServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SqrServerApplication.class, args);
	}

	@PostMapping("/find")
	public String find(@RequestBody Map<String, Double> json)
	{
		String msg = "";
		double num = json.get("num");
		double square = num * num;
		msg = "Square = " + square;
		return msg;
	}
}




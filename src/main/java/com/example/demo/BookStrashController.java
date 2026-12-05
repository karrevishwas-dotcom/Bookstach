package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookStrashController {
@GetMapping("/")
	public String Home() {
		return "Welcome to KLH Library";
				}
@GetMapping("/books")
public String book() {
	return "c++,java";
}
@GetMapping("/user")
public String user() {
	return "2510030012,vishwas,cse,klh";
}


}

package com.docker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class DockerController {

	@GetMapping("/message")
	public String getMessage() {
		return "Running on Server!!";
	}
}

package io.github.huimad13_nnh.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping("/")
	public String home() {
		return "web/home";
	}

	@GetMapping("/admin")
	public String admin() {
		return "admin/home";
	}
}

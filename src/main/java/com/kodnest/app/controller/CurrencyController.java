package com.kodnest.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.kodnest.app.services.CurrencyServices;

@Controller
@RequestMapping("/currency")
public class CurrencyController {
	CurrencyServices cs;

	public CurrencyController(CurrencyServices cs) {
		super();
		this.cs = cs;
	}
	
	@GetMapping("/")
	String index() {
		return "index";
	}

	
	@GetMapping("/convert")
	
	public String convert(@RequestParam String from,@RequestParam String to,@RequestParam double amount,Model m) {
		double result = cs.currencyConverter(from, to, amount);
		m.addAttribute("result", result);
		return "result";
	}
}

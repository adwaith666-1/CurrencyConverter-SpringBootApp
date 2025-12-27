package com.kodnest.app.services;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CurrencyServices {
	RestTemplate rs = new RestTemplate();
	
	public double currencyConverter(String from,String to,double amount) {
		 String url = "https://open.er-api.com/v6/latest/" + from;

	        Map response = rs.getForObject(url, Map.class);

	        Map rates = (Map) response.get("rates");

	        double rate = Double.parseDouble(rates.get(to).toString());

	        return rate * amount;	}
}

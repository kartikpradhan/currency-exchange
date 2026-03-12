package com.cando.microservices.currencyexchange.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.cando.microservices.currencyexchange.beans.CurrencyExchange;
import com.cando.microservices.currencyexchange.service.CurrencyExchangeService;

@RestController
public class CurrencyExchangeController {
	
	private Logger logger = LoggerFactory.getLogger(CurrencyExchangeController.class);
	@Autowired
	private Environment environment;
	@Autowired
	private CurrencyExchangeService currencyExchangeService;
	
	@GetMapping("/currency-exchange/from/{from}/to/{to}")
	public CurrencyExchange retrieveExchangeValue(
			@PathVariable String from,
			@PathVariable String to) {
		//2026-02-21T20:55:48.979+05:30[0;39m [32m INFO [currency-exchange,70fb4a77029b475823866a35d835b669,f957991d27d6efc4] [0;39m [35m43728[0;39m [2m--- [currency-exchange] [nio-8000-exec-6] [70fb4a77029b475823866a35d835b669-f957991d27d6efc4] [0;39m[36mc.c.m.c.c.CurrencyExchangeController    [0;39m [2m:[0;39m retrieveExchangeValue method called with USD to INR 
		logger.info("retrieveExchangeValue method called with {} to {} ", from, to);
		CurrencyExchange currencyExchange = currencyExchangeService.getCurrencyExchangeByFromAndTo(from, to);
		currencyExchange.setEnvironment(environment.getProperty("local.server.port"));
		return currencyExchange;
		
	}
	
	@GetMapping("/currency-exchange/pagination/{pageNo}/{pageSize}")
	public List<CurrencyExchange> pagination(@PathVariable Integer pageNo,
			@PathVariable Integer pageSize) {
		
		return currencyExchangeService.getSortAndPagination(pageNo, pageSize);
		
	}


}

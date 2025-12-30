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

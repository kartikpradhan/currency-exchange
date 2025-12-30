package com.cando.microservices.currencyexchange.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cando.microservices.currencyexchange.beans.CurrencyExchange;
import java.util.List;


public interface CurrencyExchangeRespository extends JpaRepository<CurrencyExchange, Long> {
	
	public CurrencyExchange findByFromAndTo(String from, String to);

}

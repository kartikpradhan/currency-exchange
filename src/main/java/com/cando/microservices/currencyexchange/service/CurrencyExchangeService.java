package com.cando.microservices.currencyexchange.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.cando.microservices.currencyexchange.beans.CurrencyExchange;
import com.cando.microservices.currencyexchange.repository.CurrencyExchangePaginationRespository;
import com.cando.microservices.currencyexchange.repository.CurrencyExchangeRespository;

@Service
public class CurrencyExchangeService {
	
	@Autowired
	private CurrencyExchangeRespository currencyExchangeRespository;
	
	@Autowired
	private CurrencyExchangePaginationRespository pagination;
	
	public CurrencyExchange getCurrencyExchangeByFromAndTo(String from, String to) {
		return currencyExchangeRespository.findByFromAndTo(from, to);
	}
	
	public List<CurrencyExchange> getSortAndPagination(Integer pageNo, Integer pageSize){
		PageRequest pageRequest = PageRequest.of(pageNo, pageSize);
		Page<CurrencyExchange> all = pagination.findAll(pageRequest);
		List<CurrencyExchange> content = all.getContent();
		return content;
	}

}

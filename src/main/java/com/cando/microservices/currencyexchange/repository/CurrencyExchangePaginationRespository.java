package com.cando.microservices.currencyexchange.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.cando.microservices.currencyexchange.beans.CurrencyExchange;


public interface CurrencyExchangePaginationRespository extends PagingAndSortingRepository<CurrencyExchange, Long> {
	
	public List<CurrencyExchange> findById(Long id, Pageable pageable);

}

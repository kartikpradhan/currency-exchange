package com.cando.microservices.currencyexchange.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.cando.microservices.currencyexchange.beans.CurrencyExchange;
import java.util.List;


@RepositoryRestResource(path = "exchange")
public interface CurrencyExchangeRespository2 extends JpaRepository<CurrencyExchange, Long> {

}

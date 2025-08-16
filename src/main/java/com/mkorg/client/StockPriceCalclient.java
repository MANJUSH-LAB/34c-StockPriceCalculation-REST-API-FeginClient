package com.mkorg.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(name="STOCK-PRICE-CALCULATION-SERVICE")
@FeignClient(name="STOCKPRICECALCULATION-REST-API-FEGINCLIENT")
public interface StockPriceCalclient {

	@GetMapping(value = "/stockPrice/{companyName}")
	public ResponseEntity<Double> getStockPrice
							(@PathVariable("companyName") String companyName);

}

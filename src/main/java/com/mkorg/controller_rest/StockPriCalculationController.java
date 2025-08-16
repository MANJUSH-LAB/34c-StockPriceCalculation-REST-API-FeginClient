package com.mkorg.controller_rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mkorg.client.StockPriceCalclient;

@RestController
@RequestMapping("/calc")

public class StockPriCalculationController {
	
	@Autowired
	private StockPriceCalclient stockPriceCalclient;
	
	@GetMapping(value="/calculate/{companyName}/{quantity}")
		public ResponseEntity<String> calculate(
				@PathVariable ("companyName")String companyName, 
				@PathVariable ("quantity") Integer quantity){
			
		Double totalPrice = null;
		
		ResponseEntity<Double> resEntity = 
				stockPriceCalclient.getStockPrice(companyName);
		int statusCode = resEntity.getStatusCode().value();
		
		if (statusCode==200) {
			Double companyStockPrice = 
								resEntity.getBody();
			totalPrice = quantity * companyStockPrice;
			
			String response ="Total Price ::" + totalPrice;
			
			return new ResponseEntity<String>(response, HttpStatus.OK.CREATED);
		}
			
		return new ResponseEntity<String>("COMPANY NAME NOT FOUND AT THE MOVEMENT", HttpStatus.BAD_REQUEST);
		
		
	}

}

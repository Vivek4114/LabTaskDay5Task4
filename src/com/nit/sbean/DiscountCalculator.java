package com.nit.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DiscountCalculator {
	@Autowired
	ProductDetails productDetails;

	public double calculateFinalAmount() {
		double finalPrice = productDetails.productPrice - (productDetails.productPrice * productDetails.discountPercentage/100);
		 return finalPrice;
	}

}

package com.nit.sbean;

import org.springframework.beans.factory.annotation.Value;

public class ProductDetails {

	double productPrice;
	double discountPercentage;

	public ProductDetails(double productPrice, double discountPercentage) {
		super();
		this.productPrice = productPrice;
		this.discountPercentage = discountPercentage;
	}

}

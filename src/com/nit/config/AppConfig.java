package com.nit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.nit.sbean.ProductDetails;

@Configuration
@ComponentScan("com.nit.sbean")
public class AppConfig {
	
	@Bean("pd")
	public ProductDetails getInstace() {
		return new ProductDetails(3000,15);
	}
	
	
}

package com.nit.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbean.DiscountCalculator;

public class DisplayTotalBill {
	public static void main(String[] args) {
		ApplicationContext ctx  = new AnnotationConfigApplicationContext(AppConfig.class);
		DiscountCalculator bean = ctx.getBean(DiscountCalculator.class);
		double amount = bean.calculateFinalAmount();
		System.out.println(" Final Payable  Amount is : " + amount );
		
	}

}

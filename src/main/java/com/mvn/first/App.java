package com.mvn.first;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext context = new ClassPathXmlApplicationContext("contextSpring.xml");
		
		//Cartify cart= (Cartify)context.getBean("cartify");
		Cartify cart= context.getBean("cartify",Cartify.class);
		cart.add();
		
		Desktop desk=context.getBean(Desktop.class);
	}

}

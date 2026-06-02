package com.adhiandjava;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.adhiandjava.entity.Product;
import com.adhiandjava.repo.Peoductrepo;

@SpringBootApplication
public class SpringMvcBook1Application implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(SpringMvcBook1Application.class, args);
	}

	@Autowired
	Peoductrepo peoductrepo;
	
	@Override
	public void run(String... args) throws Exception {
//		Product p1 = new Product();
//		p1.setProductId(101);
//		p1.setProductName("iPhone 15");
//		p1.setBrand("Apple");
//		p1.setPrice(79999.0);
//		p1.setQuantity(5);
//		p1.setCategory("Mobile");
//
//
//		Product p2 = new Product();
//		p2.setProductId(102);
//		p2.setProductName("Galaxy S24");
//		p2.setBrand("Samsung");
//		p2.setPrice(69999.0);
//		p2.setQuantity(8);
//		p2.setCategory("Mobile");
//
//
//		Product p3 = new Product();
//		p3.setProductId(103);
//		p3.setProductName("OnePlus 12");
//		p3.setBrand("OnePlus");
//		p3.setPrice(64999.0);
//		p3.setQuantity(6);
//		p3.setCategory("Mobile");
//
//
//		Product p4 = new Product();
//		p4.setProductId(104);
//		p4.setProductName("MacBook Air");
//		p4.setBrand("Apple");
//		p4.setPrice(99999.0);
//		p4.setQuantity(3);
//		p4.setCategory("Laptop");
//
//
//		Product p5 = new Product();
//		p5.setProductId(105);
//		p5.setProductName("HP Pavilion");
//		p5.setBrand("HP");
//		p5.setPrice(58999.0);
//		p5.setQuantity(4);
//		p5.setCategory("Laptop");
//
//
//		Product p6 = new Product();
//		p6.setProductId(106);
//		p6.setProductName("Boat Rockerz 450");
//		p6.setBrand("Boat");
//		p6.setPrice(1499.0);
//		p6.setQuantity(15);
//		p6.setCategory("Headphone");
//
//
//		Product p7 = new Product();
//		p7.setProductId(107);
//		p7.setProductName("Sony Bravia");
//		p7.setBrand("Sony");
//		p7.setPrice(55999.0);
//		p7.setQuantity(2);
//		p7.setCategory("Television");
//
//
//		Product p8 = new Product();
//		p8.setProductId(108);
//		p8.setProductName("Canon EOS 1500D");
//		p8.setBrand("Canon");
//		p8.setPrice(45999.0);
//		p8.setQuantity(7);
//		p8.setCategory("Camera");
//		
//		peoductrepo.saveAll(List.of(p1,p2,p3,p4,p5,p6,p7,p8));
	}
		
	

}

package com.jaganpractice.mds.SpringBootMDS;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.jaganpractice.mds.SpringBootMDS.Productentitty.Product;
import com.jaganpractice.mds.SpringBootMDS.Repository.ProductDAO;

@SpringBootApplication
public class App implements CommandLineRunner
{
	@Autowired
	private ProductDAO productDAO;
	
	
    public static void main( String[] args )
    {
        SpringApplication.run(App.class, args);
    }


	@Override
	public void run(String... args) throws Exception {
		System.out.println("Insertion Started");
		
		Product product = new Product(1, "Chicken", "Chennnai");
		productDAO.save(product);
		
	}
}

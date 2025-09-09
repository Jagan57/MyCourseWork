package com.jaganpractice.mds.SpringBootMDS.Productentitty;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="products")
public class Product {
	
	@Id
	private int id;
	
	private String productName;
	
	private String productFrom;

	public Product() {
		
	}
	
	

	public Product(int id, String productName, String productFrom) {
		super();
		this.id = id;
		this.productName = productName;
		this.productFrom = productFrom;
	}



	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductFrom() {
		return productFrom;
	}

	public void setProductFrom(String productFrom) {
		this.productFrom = productFrom;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", productName=" + productName + ", productFrom=" + productFrom + "]";
	}
	
	
	
	

}

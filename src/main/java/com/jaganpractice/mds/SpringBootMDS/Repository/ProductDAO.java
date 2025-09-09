package com.jaganpractice.mds.SpringBootMDS.Repository;

import org.springframework.data.repository.CrudRepository;

import com.jaganpractice.mds.SpringBootMDS.Productentitty.Product;

public interface ProductDAO extends CrudRepository<Product, Integer> {

}

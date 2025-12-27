package com.springrestapi2.productsrestapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springrestapi2.productsrestapi.entities.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer>{
Product findByProdid(int prodid);
}

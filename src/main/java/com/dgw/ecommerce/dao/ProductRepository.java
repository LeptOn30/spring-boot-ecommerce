package com.dgw.ecommerce.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dgw.ecommerce.entity.Product;


public interface ProductRepository extends JpaRepository<Product, Long>{

}

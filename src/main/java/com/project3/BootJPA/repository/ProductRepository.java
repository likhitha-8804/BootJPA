package com.project3.BootJPA.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.project3.BootJPA.model.Product;
@Component
public interface ProductRepository extends JpaRepository<Product, Long> {

}

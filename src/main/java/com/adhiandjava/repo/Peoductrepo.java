package com.adhiandjava.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adhiandjava.entity.Product;
@Repository
public interface Peoductrepo extends JpaRepository<Product, Integer>{

}

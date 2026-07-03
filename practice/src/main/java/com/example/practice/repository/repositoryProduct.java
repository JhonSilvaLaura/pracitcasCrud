package com.example.practice.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import com.example.practice.model.Product;

@Repository
public interface repositoryProduct extends ReactiveMongoRepository<Product, String> {

}

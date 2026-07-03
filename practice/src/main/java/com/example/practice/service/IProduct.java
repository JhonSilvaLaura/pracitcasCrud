package com.example.practice.service;

import com.example.practice.model.Product;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IProduct {

  Flux<Product> findAll();

  Mono<Product> findById(String id);

  Mono<Product> save(Product prdct);

  Mono<Product> update(Product prdct);

  Mono<Product> DeleteStatus(String id);

  Mono<Product> RestoreStatus(String id);

  Mono<Void> deleteById(String id);

}

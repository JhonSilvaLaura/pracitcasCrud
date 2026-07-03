package com.example.practice.service.impl;

import org.springframework.stereotype.Service;

import com.example.practice.model.Product;
import com.example.practice.repository.repositoryProduct;
import com.example.practice.service.IProduct;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ImplProduct implements IProduct {

  private final repositoryProduct repository;

  @Override
  public Flux<Product> findAll() {
    return repository.findAll();
  }

  @Override
  public Mono<Product> findById(String id) {
    return repository.findById(id);
  }

  @Override
  public Mono<Product> save(Product prdct) {
    return repository.save(prdct);
  }

  @Override
  public Mono<Product> update(Product prdct) {
    return repository.findById(prdct.getId())
        .switchIfEmpty(
            Mono.error(new RuntimeException("El producto no existe")))
        .flatMap(existing -> repository.save(prdct));
  }

  @Override
  public Mono<Product> DeleteStatus(String id) {

    return repository.findById(id)
        .switchIfEmpty(
            Mono.error(new RuntimeException("el id no existe")))
        .flatMap(existing -> {
          existing.setEstado(false);
          return repository.save(existing);
        });
  }

  @Override
  public Mono<Product> RestoreStatus(String id) {
    return repository.findById(id)
        .switchIfEmpty(
            Mono.error(new RuntimeException(
                "El id no existe")))
        .flatMap(existing -> {
          existing.setEstado(true);
          return repository.save(existing);
        });
  }

  @Override
  public Mono<Void> deleteById(String id) {
    return repository.findById(id)
        .switchIfEmpty(
            Mono.error(new RuntimeException(
                "El id no existe")))
        .flatMap(existing -> repository.deleteById(existing.getId()));
  }

}

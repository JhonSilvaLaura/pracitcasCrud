package com.example.practice.web.handler;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import org.springframework.web.reactive.function.server.ServerResponseExtensionsKt;

import com.example.practice.service.IProduct;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
@Component
public class ProductHandler {

  private final IProduct service;

  public Flux<ServerResponse> findAll(ServerRequest){
    return 
  }

}

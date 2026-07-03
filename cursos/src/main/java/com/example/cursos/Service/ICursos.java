package com.example.cursos.Service;

import com.example.cursos.Model.Cursos;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ICursos {

    Flux<Cursos> findAll();

    Mono<Cursos> findById(String id);

    Mono<Cursos> save(Cursos crs);

    Mono<Cursos> update (String id , Cursos crs);

    Mono<Cursos> deleteById(String id);

    Mono<Cursos> restoreById(String id);

    Mono<Void> delete(String id);

}

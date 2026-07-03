package com.example.estudiante.Service;

import com.example.estudiante.Model.EstsudianteModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IEstudiante {

    Flux<EstsudianteModel> findAll();

    Mono<EstsudianteModel> findById(String id);

    Mono<EstsudianteModel> save(EstsudianteModel e);

    Mono<EstsudianteModel> update(String  id, EstsudianteModel e);

    Mono<EstsudianteModel> changeStatus(String id);

    Mono<Void> delete(String id);

}

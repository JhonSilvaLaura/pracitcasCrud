package com.example.estudiante.Service.Impl;

import com.example.estudiante.Model.EstsudianteModel;
import com.example.estudiante.Repository.EstudianteRepository;
import com.example.estudiante.Service.IEstudiante;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Service
public class ImplEstudiante implements IEstudiante {

    private final EstudianteRepository repository;


    @Override
    public Flux<EstsudianteModel> findAll() {
        return repository.findAll() ;
    }

    @Override
    public Mono<EstsudianteModel> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public Mono<EstsudianteModel> save(EstsudianteModel e) {
        return repository.save(e);
    }

    @Override
    public Mono<EstsudianteModel> update(String id, EstsudianteModel e) {
        return repository.findById(id)
                .switchIfEmpty(
                        Mono.error(
                                new RuntimeException("no se encontro el id :" + id)
                        )
                )
                .flatMap( exisiting->{

                    exisiting.setName(e.getName());
                    exisiting.setLastName(e.getLastName());
                    exisiting.setEmail(e.getEmail());

                    return repository.save(exisiting);

                });
    }

    @Override
    public Mono<EstsudianteModel> changeStatus(String id) {
        return repository.findById(id)
                .switchIfEmpty(
                        Mono.error(
                                new RuntimeException("no se encontro el id :" + id)
                        )
                )
                .flatMap(
                        existing ->{

                            existing.setStatus(!existing.getStatus());

                            return repository.save(existing);
                        }
                );
    }

    @Override
    public Mono<Void> delete(String id) {
        return repository.findById(id).flatMap(repository::delete);
    }
}

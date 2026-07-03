package com.example.cursos.Service.Impl;

import com.example.cursos.Model.Cursos;
import com.example.cursos.Repository.CursosRepository;
import com.example.cursos.Service.ICursos;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Service
public class ImpCursos implements ICursos {

    private final CursosRepository repository;

    @Override
    public Flux<Cursos> findAll() {
        return repository.findAll();
    }

    @Override
    public Mono<Cursos> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public Mono<Cursos> save(Cursos crs) {
        crs.setCertificado(true);
        return repository.save(crs);
    }

    @Override
    public Mono<Cursos> update(String id, Cursos crs) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("No se encontro el id: " + id)))
                .flatMap(existing ->{
                    existing.setNombre(crs.getNombre());
                    existing.setCategoria(crs.getCategoria());
                    existing.setInstructor(crs.getInstructor());
                    existing.setDuracion(crs.getDuracion());
                    existing.setDuracion(crs.getDuracion());
                    existing.setPrecio(crs.getPrecio());
                    existing.setNivel(crs.getNivel());
                    existing.setIdioma(crs.getIdioma());
                    return repository.save(existing);
                });
    }

    @Override
    public Mono<Cursos> deleteById(String id) {
        return repository.findById(id)
                .switchIfEmpty(
                        Mono.error(new RuntimeException("No se encontro el id: " + id))
                )
                .flatMap(existing ->{
                    existing.setCertificado(false);
                    return repository.save(existing);
                });
    }

    @Override
    public Mono<Cursos> restoreById(String id) {
        return repository.findById(id)
                .switchIfEmpty(
                        Mono.error(new RuntimeException("No se encontro el id: " + id))
                )
                .flatMap(existing ->{
                    existing.setCertificado(true);
                    return repository.save(existing);
                });
    }

    @Override
    public Mono<Void> delete(String id) {
        return repository.findById(id)
                .flatMap(repository::delete);
    }
}

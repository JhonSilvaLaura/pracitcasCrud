package com.example.videojuegos.Service.Impl;

import com.example.videojuegos.Model.VideoJuegos;
import com.example.videojuegos.Repository.VideoJuegosRepository;
import com.example.videojuegos.Service.IVideoJuegos;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Service
public class ImplVideoJuegos implements IVideoJuegos {

    private final VideoJuegosRepository repository;

    @Override
    public Flux<VideoJuegos> findAll() {
        return repository.findAll();
    }

    @Override
    public Mono<VideoJuegos> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public Mono<VideoJuegos> save(VideoJuegos vg) {
        vg.setMultijugador(true);
        return repository.save(vg);
    }

    @Override
    public Mono<VideoJuegos> update(String id, VideoJuegos vg) {
        return repository.findById(id)
                .switchIfEmpty(
                        Mono.error(
                                new RuntimeException("ID no encontrado: " + id)
                        )
                )
                .flatMap(existing ->{
                    existing.setNombre(vg.getNombre());
                    existing.setDesarrollador(vg.getDesarrollador());
                    existing.setPlataforma(vg.getPlataforma());
                    existing.setGenero(vg.getGenero());
                    existing.setFechaLanzamiento(vg.getFechaLanzamiento());
                    existing.setPrecio(vg.getPrecio());
                    existing.setClasificacion(vg.getClasificacion());
                    existing.setStock(vg.getStock());

                    return repository.save(existing);
                });
    }

    @Override
    public Mono<VideoJuegos> deleteById(String id) {
        return repository.findById(id)
                .switchIfEmpty(
                        Mono.error(
                                new RuntimeException("ID no encontrado: " + id)
                        )
                )
                .flatMap(existing ->{
                    existing.setMultijugador(false);
                    return repository.save(existing);
                });
    }

    @Override
    public Mono<VideoJuegos> restoreById(String id) {
        return repository.findById(id)
                .switchIfEmpty(
                        Mono.error(
                                new RuntimeException("ID no encontrado: " + id)
                        )
                )
                .flatMap(existing ->{
                    existing.setMultijugador(true);
                    return repository.save(existing);
                });
    }

    @Override
    public Mono<Void> delete(String id) {
        return repository.findById(id)
                .flatMap(repository::delete);
    }
}

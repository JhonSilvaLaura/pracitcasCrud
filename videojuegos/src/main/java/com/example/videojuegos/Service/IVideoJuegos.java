package com.example.videojuegos.Service;

import com.example.videojuegos.Model.VideoJuegos;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IVideoJuegos {

    Flux<VideoJuegos> findAll();

    Mono<VideoJuegos> findById(String id);

    Mono<VideoJuegos> save(VideoJuegos vg);

    Mono<VideoJuegos> update(String id, VideoJuegos vg);

    Mono<VideoJuegos> deleteById(String id);

    Mono<VideoJuegos> restoreById(String id);

    Mono<Void> delete(String id);

}

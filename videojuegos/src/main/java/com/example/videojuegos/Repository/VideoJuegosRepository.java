package com.example.videojuegos.Repository;

import com.example.videojuegos.Model.VideoJuegos;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface VideoJuegosRepository extends ReactiveMongoRepository<VideoJuegos, String> {

}

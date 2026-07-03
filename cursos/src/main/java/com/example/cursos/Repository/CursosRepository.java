package com.example.cursos.Repository;

import com.example.cursos.Model.Cursos;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface CursosRepository extends ReactiveMongoRepository<Cursos, String> {
}

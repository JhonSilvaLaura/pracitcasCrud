package com.example.estudiante.Repository;

import com.example.estudiante.Model.EstsudianteModel;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstudianteRepository  extends ReactiveMongoRepository<EstsudianteModel,String> {
}

package com.example.estudiante.Rest;


import com.example.estudiante.Model.EstsudianteModel;
import com.example.estudiante.Service.IEstudiante;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/estudiantes")
public class EstudianteRest {

    private final IEstudiante service;

    @GetMapping
    public Flux<EstsudianteModel> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<EstsudianteModel> findById(@PathVariable String id){
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<EstsudianteModel> save(@RequestBody EstsudianteModel model){
        return service.save(model);
    }

    @PutMapping("/{id}")
    public Mono<EstsudianteModel> update(@PathVariable String id, @RequestBody EstsudianteModel e){
        return service.update(id, e);
    }

    @PatchMapping("/changeStatus/{id}")
    public Mono<EstsudianteModel> changeStatus(@PathVariable String id){
        return service.changeStatus(id);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id){
        return service.delete(id);
    }



}

package com.example.cursos.Rest;


import com.example.cursos.Model.Cursos;
import com.example.cursos.Service.ICursos;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/cursos")
@CrossOrigin(origins = "*")
public class CursosRest {

    private final ICursos service;

    @GetMapping
    public Flux<Cursos> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Cursos> findById(@PathVariable String id){
        return service.findById(id);
    }

    @PostMapping
    public Mono<Cursos> save(@RequestBody Cursos crs){
        return service.save(crs);
    }

    @PutMapping("/{id}")
    public Mono<Cursos> update(@PathVariable String id, @RequestBody Cursos crs){
        return service.update(id,crs);
    }

    @PatchMapping("/{id}/removeLogically")
    public Mono<Cursos> deleteById(@PathVariable String id){
        return service.deleteById(id);
    }

    @PatchMapping("/{id}/restoreLogically")
    public Mono<Cursos> restoreById(@PathVariable String id){
        return service.restoreById(id);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return service.delete(id);
    }

}

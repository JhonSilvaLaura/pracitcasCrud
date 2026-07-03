package com.example.videojuegos.Rest;


import com.example.videojuegos.Model.VideoJuegos;
import com.example.videojuegos.Service.IVideoJuegos;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/videojuegos")
public class VideoJuegosRest {

    private final IVideoJuegos service;

    @GetMapping
    public Flux<VideoJuegos> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<VideoJuegos> findById(@PathVariable String id){
        return  service.findById(id);
    }

    @PostMapping
    public Mono<VideoJuegos> save(@RequestBody VideoJuegos vg){
        return service.save(vg);
    }

    @PutMapping("/{id}")
    public Mono<VideoJuegos> update(@PathVariable String id,  @RequestBody VideoJuegos vg) {
        return service.update(id,vg);
    }

    @PatchMapping("/{id}/removeLogically")
    public Mono<VideoJuegos> deleteById(@PathVariable String id){
        return service.deleteById(id);
    }

    @PatchMapping("/{id}/restoreLogically")
    public Mono<VideoJuegos> restoreById(@PathVariable String id){
        return service.restoreById(id);
    }


    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id){
        return service.delete(id);
    }

}

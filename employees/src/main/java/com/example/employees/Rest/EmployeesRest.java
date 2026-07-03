package com.example.employees.Rest;


import com.example.employees.Model.EmployeesModel;
import com.example.employees.Service.IEmployees;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeesRest {


    private final IEmployees service;


    @GetMapping
    public Flux<EmployeesModel> findAll(){
        return service.findAll();
    }


    @GetMapping("/{id}")
    public Mono<EmployeesModel> findById(@PathVariable String id){
        return service.findById(id);
    }

    @PostMapping
    public Mono<EmployeesModel> save(@RequestBody EmployeesModel eple){
        return service.save(eple);
    }

    @PutMapping("/{id}")
    public Mono<EmployeesModel> update(@PathVariable String id, @RequestBody EmployeesModel eple){
        eple.setActive(true);
        eple.setCreatedAt(LocalDate.now());
        return service.update(id,eple);
    }

    @PatchMapping("/{id}/removeStatus")
    public Mono<EmployeesModel>  deleteById(@PathVariable String id ){
        return service.deleteById(id);
    }

    @PatchMapping("/{id}/restoreStatus")
    public Mono<EmployeesModel> restoreById(@PathVariable String id){
        return service.restoreById(id);
    }


    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id ){
        return service.delete(id);
    }

}

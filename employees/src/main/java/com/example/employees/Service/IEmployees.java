package com.example.employees.Service;

import com.example.employees.Model.EmployeesModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IEmployees {


    Flux<EmployeesModel> findAll();

    Mono<EmployeesModel> findById(String id);

    Mono<EmployeesModel>  save(EmployeesModel eple);

    Mono<EmployeesModel> update(String id, EmployeesModel eple);

    Mono<EmployeesModel> deleteById(String id);

    Mono<EmployeesModel> restoreById(String id);

    Mono<Void> delete(String id);


}

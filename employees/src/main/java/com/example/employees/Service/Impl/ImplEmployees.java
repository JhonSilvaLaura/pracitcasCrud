package com.example.employees.Service.Impl;

import com.example.employees.Model.EmployeesModel;
import com.example.employees.Repository.EmployeesRepository;
import com.example.employees.Service.IEmployees;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@RequiredArgsConstructor
@Service
public class ImplEmployees implements IEmployees {

    private final EmployeesRepository repository;

    @Override
    public Flux<EmployeesModel> findAll() {
        log.info("Listando los empleados");
        return repository.findAll();
    }

    @Override
    public Mono<EmployeesModel> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public Mono<EmployeesModel> save(EmployeesModel eple) {
        return repository.save(eple);
    }

    @Override
    public Mono<EmployeesModel> update(String id, EmployeesModel eple) {
        return repository.findById(id)
                .switchIfEmpty(
                        Mono.error(
                                new RuntimeException("El id no existe: " + id)
                        )
                )
            .flatMap(
                    existing -> {
                        existing.setFirstName(eple.getFirstName());
                        existing.setLastName(eple.getLastName());
                        existing.setEmail(eple.getEmail());
                        existing.setPhone(eple.getPhone());
                        existing.setPosition(eple.getPosition());
                        existing.setSalary(eple.getSalary());
                        existing.setDepartment(eple.getDepartment());

                        return repository.save(existing);
                    }
            );
    }

    @Override
    public Mono<EmployeesModel> deleteById(String id) {
        return repository.findById(id)
                .switchIfEmpty(
                        Mono.error(
                                new RuntimeException("El id NO existe: " + id)
                        )
                )
                .flatMap(
                        existing -> {
                            existing.setActive(false);
                            return repository.save(existing);
                        }
                );
    }

    @Override
    public Mono<EmployeesModel> restoreById(String id) {
        return repository.findById(id)
                .switchIfEmpty(
                        Mono.error(
                                new RuntimeException(
                                        "El id No existe" + id
                                )
                        )
                )
                .flatMap(
                        existing ->{
                            existing.setActive(true);
                            return repository.save(existing);
                        }
                );
    }

    @Override
    public Mono<Void> delete(String id) {
        return repository.findById(id)
                .flatMap(repository::delete);
    }
}

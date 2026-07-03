package com.example.employees.Repository;

import com.example.employees.Model.EmployeesModel;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeesRepository extends ReactiveMongoRepository<EmployeesModel, String> {
}

package com.example.employees.Model;


//import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(collection = "employees")
public class EmployeesModel {

    @Id
    private String id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private String position;

    private Double salary;

   // @JsonFormat(pattern = "dd-MMM-yyyy")
    private LocalDate hireDate;

    private String department;

    private Boolean active = true;

    private LocalDate createdAt = LocalDate.now();

    /*
    CREATE TABLE employees (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20),
    position VARCHAR(50),
    salary DECIMAL(10,2),
    hire_date DATE,
    department VARCHAR(50),
    active BOOLEAN,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );
    * */

}

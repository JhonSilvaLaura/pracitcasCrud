package com.example.estudiante.Model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "estudiante")
public class EstsudianteModel {


    @Id
    private  String id;

    private String name;

    private String lastName;

    private String email;

    private Boolean status = true;

}

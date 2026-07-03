package com.example.cursos.Model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "cursos")
public class Cursos {

    @Id
    private String id;

    private String nombre;

    private String categoria;

    private String instructor;

    private Integer duracion;

    private String modalidad;

    private Double precio;

    private String nivel;

    private String idioma;

    private Boolean certificado = true;

    /*
    CREATE TABLE cursos (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100),
    categoria VARCHAR(50),
    instructor VARCHAR(100),
    duracion_horas INT,
    modalidad VARCHAR(30),
    precio DECIMAL(10,2),
    nivel VARCHAR(30),
    idioma VARCHAR(50),
    certificado BOOLEAN
);
    */


}

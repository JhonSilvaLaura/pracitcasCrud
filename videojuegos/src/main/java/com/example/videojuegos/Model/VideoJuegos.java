package com.example.videojuegos.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "videoJuegos")
public class VideoJuegos {


    @Id
    private String id;

    private String nombre;

    private String desarrollador;

    private String plataforma;

    private String genero;

    private LocalDate fechaLanzamiento;

    private  Double precio;

    private String clasificacion;

    private Boolean multijugador = true;

    private Integer stock;


    /*
    * CREATE TABLE videojuegos (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100),
    desarrollador VARCHAR(100),
    plataforma VARCHAR(50),
    genero VARCHAR(50),
    fecha_lanzamiento DATE,
    precio DECIMAL(10,2),
    clasificacion VARCHAR(20),
    multijugador BOOLEAN,
    stock INT
);
    * */

}

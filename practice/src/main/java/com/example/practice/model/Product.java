package com.example.practice.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Document(collection = "product")
@AllArgsConstructor
@NoArgsConstructor
public class Product {

  @Id
  private String id;

  private String nombre;

  private String descripcion;

  private String categoria;

  private Double precio;

  private Integer stock;

  private Boolean estado = true;

  private LocalDate fechaCreacion = LocalDate.now();

}

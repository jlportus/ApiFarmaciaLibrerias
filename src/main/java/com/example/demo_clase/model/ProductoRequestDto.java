package com.example.demo_clase.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({"requiereReceta","nombre", "precioBase", "tipoIva", "stock"})
public class ProductoRequestDto {
	  public String nombre;
	  
	  @JsonIgnore
	  public double precioBase;
	  public double tipoIva; // 0.10 = 10%
	  public int stock;
	  public boolean requiereReceta;
	}
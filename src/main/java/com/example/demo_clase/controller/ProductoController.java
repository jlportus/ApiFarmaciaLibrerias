package com.example.demo_clase.controller;

import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo_clase.model.ProductoRequestDto;
import com.example.demo_clase.service.ProductoService;


@RestController
@RequestMapping("/api/productos")
public class ProductoController {
	
	 private final ProductoService service;
	 
	 public ProductoController(ProductoService service) {
		    this.service = service;
		  }

	 @PutMapping("/{codigo}")
	 public void put(@PathVariable String codigo, @RequestBody ProductoRequestDto dto) throws Exception {
		    service.registrar(codigo, dto);
		  }
	 
}

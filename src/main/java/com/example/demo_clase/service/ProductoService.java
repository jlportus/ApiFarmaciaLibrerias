package com.example.demo_clase.service;

import org.springframework.stereotype.Service;

import com.example.demo_clase.model.ProductoRequestDto;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class ProductoService {

	private static final Logger log = LoggerFactory.getLogger(ProductoService.class);
	
	private final ObjectMapper mapper = new ObjectMapper();
	
	
	public void registrar(String codigo, ProductoRequestDto dto) throws Exception {
	    String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(dto);
	    //System.out.println("DEBUG Jackson entrada codigo=" + codigo + " payload=" + json);
	    
	    log.error("hola mundo Jackson entrada codigo={} payload={}", codigo, json);
	  }
}

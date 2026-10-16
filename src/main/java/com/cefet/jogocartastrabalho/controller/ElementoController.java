package com.cefet.jogocartastrabalho.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cefet.jogocartastrabalho.dto.ElementoResponseDTO;
import com.cefet.jogocartastrabalho.service.ElementoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/elementos")
@Tag(name = "Elemento")
@CrossOrigin(origins = "*") // Allows all origins
public class ElementoController {
	@Autowired
	private ElementoService elementoService;
	
	@GetMapping
    public ResponseEntity<List<ElementoResponseDTO>> listar() {
        List<ElementoResponseDTO> elementos = elementoService.listar();
        return ResponseEntity.ok(elementos);
    }
	
    @GetMapping("/{id}")
    @Operation(summary = "Buscar elemento por ID")
    public ResponseEntity<ElementoResponseDTO> buscarPorId(@PathVariable Long id) {
    	ElementoResponseDTO elementoResponseDTO = elementoService.buscarPorId(id);
        return ResponseEntity.ok(elementoResponseDTO);
    }
}

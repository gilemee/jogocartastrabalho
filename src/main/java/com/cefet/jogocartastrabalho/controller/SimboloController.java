package com.cefet.jogocartastrabalho.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.cefet.jogocartastrabalho.dto.SimboloResponseDTO;
import com.cefet.jogocartastrabalho.service.SimboloService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/simbolos")
@Tag(name = "Símbolo")
@CrossOrigin(origins = "*") // Allows all origins
public class SimboloController {
	@Autowired
	private SimboloService simboloService;
	
	@GetMapping
    public ResponseEntity<List<SimboloResponseDTO>> listar() {
        List<SimboloResponseDTO> simbolos = simboloService.listar();
        return ResponseEntity.ok(simbolos);
    }
	
    @GetMapping("/{id}")
    @Operation(summary = "Buscar simbolo por ID")
    public ResponseEntity<SimboloResponseDTO> buscarPorId(@PathVariable Long id) {
    	SimboloResponseDTO simboloResponseDTO = simboloService.buscarPorId(id);
        return ResponseEntity.ok(simboloResponseDTO);
    }
    
	@GetMapping("/monstro/{monstroId}")
	public ResponseEntity<List<SimboloResponseDTO>> listarPorMonstro(@PathVariable Long monstroId) {
		List<SimboloResponseDTO> simbolos = simboloService.listarPorMonstro(monstroId);
		return ResponseEntity.ok(simbolos);
	}
}

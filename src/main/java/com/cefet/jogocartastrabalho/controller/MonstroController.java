package com.cefet.jogocartastrabalho.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cefet.jogocartastrabalho.dto.MonstroResponseDTO;
import com.cefet.jogocartastrabalho.service.MonstroService;

@RestController
@RequestMapping("/monstros")
@CrossOrigin(origins = "*") // Allows all origins
public class MonstroController {
	@Autowired
	private MonstroService monstroService;
	
	@GetMapping
    public ResponseEntity<List<MonstroResponseDTO>> listar() {
        List<MonstroResponseDTO> monstros = monstroService.listar();
        return ResponseEntity.ok(monstros);
    }
	
    @GetMapping("/{id}")
    public ResponseEntity<MonstroResponseDTO> buscarPorId(@PathVariable Long id) {
    	MonstroResponseDTO monstroResponseDTO = monstroService.buscarPorId(id);
        return ResponseEntity.ok(monstroResponseDTO);
    }
    
    @GetMapping("/elemento/{elementoId}")
    public ResponseEntity<List<MonstroResponseDTO>> buscarPorElementoId(@PathVariable Long elementoId) {
        List<MonstroResponseDTO> monstros = monstroService.buscarPorElementoId(elementoId);
        return ResponseEntity.ok(monstros);
    }
}

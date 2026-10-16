
package com.cefet.jogocartastrabalho.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cefet.jogocartastrabalho.dto.DeckRequestDTO;
import com.cefet.jogocartastrabalho.dto.DeckResponseDTO;
import com.cefet.jogocartastrabalho.service.DeckService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/decks")
@CrossOrigin(origins = "*")
public class DeckController {

	@Autowired
	private DeckService deckService;

	// Lista todos os decks (somente administrador, conforme SecurityConfig)
	@GetMapping
	public ResponseEntity<List<DeckResponseDTO>> listar() {
		List<DeckResponseDTO> decks = deckService.listar();
		return ResponseEntity.ok(decks);
	}

	// Busca um deck pelo ID
	@GetMapping("/{id}")
	public ResponseEntity<DeckResponseDTO> buscarPorId(@PathVariable Long id) {

		DeckResponseDTO deckResponseDTO = deckService.buscarPorId(id);
		return ResponseEntity.ok(deckResponseDTO);
	}

	// Cria um deck
	@PostMapping
	public ResponseEntity<DeckResponseDTO> inserir(@RequestHeader("Authorization") String authorization,
			@Valid @RequestBody DeckRequestDTO deckRequestDTO) {

		String token = authorization.replace("Bearer ", "");

		DeckResponseDTO deckResponseDTO = deckService.inserir(deckRequestDTO, token);

		return ResponseEntity.status(HttpStatus.CREATED).body(deckResponseDTO);
	}

	// Atualiza um deck
	@PutMapping("/{id}")
	public ResponseEntity<DeckResponseDTO> atualizar(@PathVariable Long id,
			@Valid @RequestBody DeckRequestDTO deckRequestDTO, @RequestHeader("Authorization") String authorization) {
		String token = authorization.replace("Bearer ", "");

		DeckResponseDTO deckResponseDTO = deckService.atualizar(id, deckRequestDTO, token);

		return ResponseEntity.ok(deckResponseDTO);
	}

	// Exclui um deck
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Long id) {
		deckService.excluir(id);
		return ResponseEntity.noContent().build();
	}

	// Lista somente os decks do usuário autenticado
	@GetMapping("/meus")
	public ResponseEntity<List<DeckResponseDTO>> listarMeusDecks(@RequestHeader("Authorization") String authorization) {
		String token = authorization.replace("Bearer ", "");
		
		List<DeckResponseDTO> decks = deckService.listarPorUsuario(token);

		return ResponseEntity.ok(decks);
	}
}

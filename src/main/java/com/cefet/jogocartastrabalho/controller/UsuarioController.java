package com.cefet.jogocartastrabalho.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.cefet.jogocartastrabalho.dto.UsuarioRequestDTO;
import com.cefet.jogocartastrabalho.dto.UsuarioResponseDTO;
import com.cefet.jogocartastrabalho.dto.UsuarioSenhaRequestDTO;
import com.cefet.jogocartastrabalho.entity.Arquivo;
import com.cefet.jogocartastrabalho.service.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuarios")
@Tag(name = "Usuário")
@CrossOrigin(origins = "*") // Allows all origins
public class UsuarioController {

	@Autowired
	private UsuarioService usuarioService;

	@GetMapping
	@Operation(summary = "Listar usuários")
	public ResponseEntity<List<UsuarioResponseDTO>> listar() {
		List<UsuarioResponseDTO> usuarios = usuarioService.listar();
		return ResponseEntity.ok(usuarios);
	}

	@GetMapping("/{id}")
	@Operation(summary = "Buscar usuário por ID")
	public ResponseEntity<UsuarioResponseDTO> buscarPorId(@PathVariable Long id) {
		UsuarioResponseDTO usuarioResponseDTO = usuarioService.buscarPorId(id);
		return ResponseEntity.ok(usuarioResponseDTO);
	}

	@PostMapping
	@Operation(summary = "Cadastrar usuário")
	public ResponseEntity<UsuarioResponseDTO> inserir(@Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO) {
		UsuarioResponseDTO usuarioResponseDTO = usuarioService.inserir(usuarioRequestDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(usuarioResponseDTO);
	}

	@PatchMapping("/senha")
	public ResponseEntity<UsuarioResponseDTO> atualizarSenha(@RequestHeader("Authorization") String authorization,
			@Valid @RequestBody UsuarioSenhaRequestDTO dto) {

		String token = authorization.replace("Bearer ", "");

		return ResponseEntity.ok(usuarioService.atualizarSenha(token, dto));
	}

	@DeleteMapping("/excluir")
	public ResponseEntity<Void> excluir(@RequestHeader("Authorization") String authorization) {
		String token = authorization.replace("Bearer ", "");

		usuarioService.excluir(token);

		return ResponseEntity.noContent().build();
	}

	@GetMapping("/existe")
	@Operation(summary = "Verificar existência de login")
	public ResponseEntity<Boolean> existeLogin(@RequestParam String login) {
		return ResponseEntity.ok(usuarioService.existeLogin(login));
	}

	@PatchMapping("/foto")
	public ResponseEntity<Arquivo> uploadFoto(@RequestParam("arquivo") MultipartFile arquivo,
			@RequestHeader("Authorization") String authorization) throws IOException {

		String token = authorization.replace("Bearer ", "");

		Arquivo resultado = usuarioService.uploadFoto(arquivo, token);

		return ResponseEntity.ok(resultado);
	}

}
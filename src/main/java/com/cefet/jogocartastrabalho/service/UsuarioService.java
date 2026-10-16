package com.cefet.jogocartastrabalho.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.cefet.jogocartastrabalho.dto.UsuarioRequestDTO;
import com.cefet.jogocartastrabalho.dto.UsuarioResponseDTO;
import com.cefet.jogocartastrabalho.dto.UsuarioSenhaRequestDTO;
import com.cefet.jogocartastrabalho.entity.Arquivo;
import com.cefet.jogocartastrabalho.entity.Usuario;
import com.cefet.jogocartastrabalho.exception.BusinessException;
import com.cefet.jogocartastrabalho.exception.ResourceNotFoundException;
import com.cefet.jogocartastrabalho.repository.UsuarioRepository;
import com.cefet.jogocartastrabalho.security.JwtService;

import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private ArquivoService arquivoService;
    
    @Autowired
    private JwtService jwtService;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Transactional(readOnly = true)
	public List<UsuarioResponseDTO> listar() {
		List<Usuario> usuarios = usuarioRepository.findAll();
		return usuarios.stream().map(UsuarioResponseDTO::new).toList();
	}

	@Transactional(readOnly = true)
	public UsuarioResponseDTO buscarPorId(Long id) {
		Usuario usuario = usuarioRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado. Id: " + id));

		return new UsuarioResponseDTO(usuario);
	}

	@Transactional
	public UsuarioResponseDTO inserir(UsuarioRequestDTO dto) {

		if (usuarioRepository.existsByLogin(dto.getLogin())) {
			throw new BusinessException("Este login já está cadastrado.");
		}

		Usuario usuario = new Usuario();
		usuario.setLogin(dto.getLogin());

		usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
		usuario.setPerfil(dto.getPerfil());

		return new UsuarioResponseDTO(usuarioRepository.save(usuario));
	}

	@Transactional
	public UsuarioResponseDTO atualizarSenha(String token, UsuarioSenhaRequestDTO dto) {

    	Long id = jwtService.getId(token);
    	
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Usuário não encontrado. Id: " + id));

		usuario.setSenha(passwordEncoder.encode(dto.getSenha()));

		return new UsuarioResponseDTO(usuarioRepository.save(usuario));
	}

	@Transactional
	public void excluir(String token) {

    	Long id = jwtService.getId(token);
    	
        usuarioRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Usuário não encontrado. Id: " + id));

		usuarioRepository.deleteById(id);
	}

	@Transactional(readOnly = true)
	public Boolean existeLogin(String login) {
		return usuarioRepository.existsByLogin(login);
	}

	@Transactional
	public Arquivo uploadFoto(MultipartFile arquivo, String token) throws IOException {
    	Long id = jwtService.getId(token);
    	
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Usuário não encontrado. Id: " + id));

		if (arquivo == null) {
			throw new ResourceNotFoundException("Arquivo não pode ser nulo.");
		}

		Arquivo resultado = arquivoService.salvar(arquivo);

		usuario.setFoto(resultado);

		usuarioRepository.save(usuario);

		return resultado;
	}
}

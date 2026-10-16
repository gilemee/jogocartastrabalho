
package com.cefet.jogocartastrabalho.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cefet.jogocartastrabalho.dto.AutenticacaoRequestDTO;
import com.cefet.jogocartastrabalho.dto.AutenticacaoResponseDTO;
import com.cefet.jogocartastrabalho.entity.Usuario;
import com.cefet.jogocartastrabalho.exception.BusinessException;
import com.cefet.jogocartastrabalho.repository.UsuarioRepository;
import com.cefet.jogocartastrabalho.security.JwtService;

@Service
public class AutenticacaoService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Transactional
    public AutenticacaoResponseDTO autenticar(AutenticacaoRequestDTO dto) {

        Usuario usuario = usuarioRepository.findByLogin(dto.getLogin());

        if (usuario == null) {
            throw new BusinessException("Login ou senha inválidos.");
        }

        String senhaArmazenada = usuario.getSenha();
        String senhaInformada = dto.getSenha();
        boolean senhaValida;

        // Senha já protegida com BCrypt
        if (senhaArmazenada.startsWith("$2a$")
                || senhaArmazenada.startsWith("$2b$")
                || senhaArmazenada.startsWith("$2y$")) {

            senhaValida = passwordEncoder.matches(
                    senhaInformada, senhaArmazenada);

        } else {
            // Compatibilidade com senhas antigas em texto puro
            senhaValida = senhaArmazenada.equals(senhaInformada);

            // Converte a senha antiga para hash após validar
            if (senhaValida) {
                usuario.setSenha(passwordEncoder.encode(senhaInformada));
                usuarioRepository.save(usuario);
            }
        }

        if (!senhaValida) {
            throw new BusinessException("Login ou senha inválidos.");
        }

        String token = jwtService.gerarToken(usuario);

        return new AutenticacaoResponseDTO(usuario, token);
    }
}

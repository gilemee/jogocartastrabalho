package com.cefet.jogocartastrabalho.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cefet.jogocartastrabalho.dto.SimboloResponseDTO;
import com.cefet.jogocartastrabalho.entity.MonstroSimbolo;
import com.cefet.jogocartastrabalho.entity.Simbolo;
import com.cefet.jogocartastrabalho.exception.ResourceNotFoundException;
import com.cefet.jogocartastrabalho.repository.MonstroSimboloRepository;
import com.cefet.jogocartastrabalho.repository.SimboloRepository;

@Service
public class SimboloService {
	@Autowired
	private SimboloRepository simboloRepository;
	@Autowired
	private MonstroSimboloRepository monstroSimboloRepository;
	
	@Transactional(readOnly = true)
	public List<SimboloResponseDTO> listar() {
		List<Simbolo> simbolos = simboloRepository.findAll();
		return simbolos.stream().map(SimboloResponseDTO::new).toList();
	}
	
    @Transactional(readOnly = true)
    public SimboloResponseDTO buscarPorId(Long id) {
        Simbolo simbolo = simboloRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Símbolo não encontrado. Id: " + id));

        return new SimboloResponseDTO(simbolo);
    }
    
    @Transactional(readOnly = true)
    public List<SimboloResponseDTO> listarPorMonstro(Long monstroId) {
    	List<MonstroSimbolo> monstroSimbolos = monstroSimboloRepository.findByMonstroId(monstroId);
    	List<SimboloResponseDTO> simbolos = new ArrayList<SimboloResponseDTO>();
    	
    	for (MonstroSimbolo monstroSimbolo : monstroSimbolos) {
			simbolos.add(new SimboloResponseDTO(monstroSimbolo.getSimbolo()));
		}
    	
    	return simbolos;
    }
}

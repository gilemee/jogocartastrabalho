package com.cefet.jogocartastrabalho.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cefet.jogocartastrabalho.entity.Arquivo;
import com.cefet.jogocartastrabalho.service.ArquivoService;


@RestController
@RequestMapping("/arquivos")
public class ArquivoController {

    @Autowired
    private ArquivoService arquivoService;

    @GetMapping("/{id}")
    public ResponseEntity<Arquivo> buscarPorId(@PathVariable Long id) {
        Arquivo arquivo = arquivoService.buscarPorId(id);
        return ResponseEntity.ok(arquivo);
    }    
}
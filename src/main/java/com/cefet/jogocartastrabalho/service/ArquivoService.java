package com.cefet.jogocartastrabalho.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cefet.jogocartastrabalho.entity.Arquivo;
import com.cefet.jogocartastrabalho.repository.ArquivoRepository;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

@Service
public class ArquivoService {

    @Autowired
    private ArquivoRepository arquivoRepository;

    @Autowired
    private Cloudinary cloudinary;

    public Arquivo salvar(MultipartFile arquivo) throws IOException {

        String nomeOriginal = arquivo.getOriginalFilename();

        Map resultadoUpload = cloudinary.uploader().upload(arquivo.getBytes(), ObjectUtils.asMap("folder", "api-upload",  "resource_type", "auto"));

        String publicId = resultadoUpload.get("public_id").toString();
        String url = resultadoUpload.get("secure_url").toString();

        Arquivo entidade = new Arquivo();

        entidade.setNomeOriginal(nomeOriginal);
        entidade.setNomeArmazenado(publicId);
        entidade.setTipo(arquivo.getContentType());
        entidade.setTamanho(arquivo.getSize());
        entidade.setCaminho(publicId);
        entidade.setUrl(url);

        return arquivoRepository.save(entidade);
    }

    public List<Arquivo> listar() {
        return arquivoRepository.findAll();
    }

    public Arquivo buscarPorId(Long id) {
        return arquivoRepository.findById(id).orElseThrow(() -> new RuntimeException("Arquivo não encontrado."));
    }

    public void excluir(Long id) throws IOException {
        Arquivo arquivo = arquivoRepository.findById(id).orElseThrow(() -> new RuntimeException("Arquivo não encontrado."));
        cloudinary.uploader().destroy(arquivo.getCaminho(), ObjectUtils.asMap("resource_type", "image"));
        arquivoRepository.delete(arquivo);
    }
}
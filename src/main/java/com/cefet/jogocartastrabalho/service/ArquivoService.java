package com.cefet.jogocartastrabalho.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cefet.jogocartastrabalho.entity.Arquivo;
import com.cefet.jogocartastrabalho.repository.ArquivoRepository;

@Service
public class ArquivoService {

	@Autowired
	private ArquivoRepository arquivoRepository;

	@Value("${app.upload.dir}")
	private String diretorioUpload;

	public Arquivo salvar(MultipartFile arquivo) throws IOException {

		Path diretorio = Paths.get(diretorioUpload);

		if (!Files.exists(diretorio)) {
			Files.createDirectories(diretorio);
		}

		String nomeOriginal = arquivo.getOriginalFilename();

		String extensao = "";

		if (nomeOriginal != null && nomeOriginal.contains(".")) {
			extensao = nomeOriginal.substring(nomeOriginal.lastIndexOf("."));
		}

		String nomeArmazenado = UUID.randomUUID().toString() + extensao;

		Path destino = diretorio.resolve(nomeArmazenado);

		Files.copy(arquivo.getInputStream(), destino, StandardCopyOption.REPLACE_EXISTING);

		Arquivo entidade = new Arquivo();

		entidade.setNomeOriginal(nomeOriginal);
		entidade.setNomeArmazenado(nomeArmazenado);
		entidade.setTipo(arquivo.getContentType());
		entidade.setTamanho(arquivo.getSize());
		entidade.setCaminho(destino.toString());

		return arquivoRepository.save(entidade);
	}
}

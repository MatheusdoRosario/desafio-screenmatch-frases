package com.rosario.screenmatch_frases.service;

import com.rosario.screenmatch_frases.dto.TituloDTO;
import com.rosario.screenmatch_frases.model.Titulo;
import com.rosario.screenmatch_frases.repository.TituloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TituloService {

    @Autowired
    private TituloRepository repository;


    public TituloDTO obterFrases() {
        Titulo titulo = repository.obterTitulosAleatorio().get();
        return new TituloDTO(titulo.getTitulo(), titulo.getFrases(), titulo.getPersonagem(), titulo.getPoster());
    }
}

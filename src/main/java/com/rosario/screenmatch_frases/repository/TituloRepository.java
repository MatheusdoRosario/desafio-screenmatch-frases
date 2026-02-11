package com.rosario.screenmatch_frases.repository;

import com.rosario.screenmatch_frases.model.Titulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface TituloRepository extends JpaRepository<Titulo, Long> {


    @Query("SELECT t FROM Titulo t ORDER BY FUNCTION('RANDOM') LIMIT 1")
    Optional<Titulo> obterTitulosAleatorio();
}

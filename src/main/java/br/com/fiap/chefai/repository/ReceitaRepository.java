package br.com.fiap.chefai.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.chefai.model.Receita;

public interface ReceitaRepository extends JpaRepository<Receita, Long>{
    
}

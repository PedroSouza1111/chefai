package br.com.fiap.chefai.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.chefai.model.Ingrediente;

public interface IngredienteRepository extends JpaRepository<Ingrediente, Long>{
    
}

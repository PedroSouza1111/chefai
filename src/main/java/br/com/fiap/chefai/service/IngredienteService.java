package br.com.fiap.chefai.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.chefai.model.Ingrediente;
import br.com.fiap.chefai.repository.IngredienteRepository;

@Service
public class IngredienteService {

    @Autowired
    private IngredienteRepository ingredienteRepository;

    public void salvar(Ingrediente ingrediente) {
        ingredienteRepository.save(ingrediente);
    }

    public Long deletar(Long ingredienteId) {
        Ingrediente ingrediente = ingredienteRepository.findById(ingredienteId)
                .orElseThrow(() -> new RuntimeException("Ingrediente não encontrado"));

        Long receitaId = ingrediente.getReceita().getId();

        ingredienteRepository.delete(ingrediente);

        return receitaId;
    }
}

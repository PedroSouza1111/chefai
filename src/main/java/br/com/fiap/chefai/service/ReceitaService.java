package br.com.fiap.chefai.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.chefai.model.Receita;
import br.com.fiap.chefai.repository.ReceitaRepository;

@Service
public class ReceitaService {

    @Autowired
    private ReceitaRepository receitaRepository;

    public List<Receita> buscarTodas() {
        return receitaRepository.findAll();
    }

    public void salvar(Receita receita) {
        receitaRepository.save(receita);
    }

    public Receita buscarPorId(Long id) {
        return receitaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Receita não encontrada"));
    }

    public void deletarPorId(Long id) {
        receitaRepository.deleteById(id);
    }
}

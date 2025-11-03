package br.com.fiap.chefai.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.com.fiap.chefai.model.Ingrediente;
import br.com.fiap.chefai.model.Receita;
import br.com.fiap.chefai.service.AiService;
import br.com.fiap.chefai.service.IngredienteService;
import br.com.fiap.chefai.service.ReceitaService;

@Controller
@RequestMapping("/receitas")
public class ReceitaController {

    @Autowired
    private ReceitaService receitaService;

    @Autowired
    private IngredienteService ingredienteService;

    @Autowired
    private AiService aiService;

    @GetMapping
    public String listarReceitas(Model model) {

        model.addAttribute("listaDeReceitas", receitaService.buscarTodas());

        return "lista-receitas";
    }

    @GetMapping("/nova")
    public String mostrarFormularioNovaReceita(Model model) {

        model.addAttribute("receita", new Receita());

        return "form-receita";
    }

    @PostMapping("/salvar")
    public String salvarReceita(@ModelAttribute Receita receita) {

        receitaService.salvar(receita);

        return "redirect:/receitas";
    }

    @GetMapping("/detalhe/{id}")
    public String verDetalhes(@PathVariable Long id, Model model) {

        Receita receita = receitaService.buscarPorId(id);

        model.addAttribute("receita", receita);

        model.addAttribute("novoIngrediente", new Ingrediente());

        return "detalhe-receita";
    }

    @PostMapping("/ingrediente/salvar/{receitaId}")
    public String salvarIngrediente(@PathVariable Long receitaId,
            @ModelAttribute Ingrediente novoIngrediente) {

        Receita receita = receitaService.buscarPorId(receitaId);

        novoIngrediente.setReceita(receita);

        ingredienteService.salvar(novoIngrediente);

        return "redirect:/receitas/detalhe/" + receitaId;
    }

    @GetMapping("/ingrediente/deletar/{ingredienteId}")
    public String deletarIngrediente(@PathVariable Long ingredienteId) {

        Long receitaId = ingredienteService.deletar(ingredienteId);

        return "redirect:/receitas/detalhe/" + receitaId;
    }

    @GetMapping("/deletar/{id}")
    public String deletarReceita(@PathVariable Long id) {
        receitaService.deletarPorId(id);

        return "redirect:/receitas";
    }

    @PostMapping("/ia/sugerir/{id}")
    public String gerarSugestao(
            @PathVariable Long id,
            @RequestParam String tipoSugestao,
            RedirectAttributes redirectAttributes 
    ) {
        Receita receita = receitaService.buscarPorId(id);
        
        String sugestaoDaIA = aiService.gerarSugestao(receita, tipoSugestao);
        
        redirectAttributes.addFlashAttribute("sugestaoIA", sugestaoDaIA);

        return "redirect:/receitas/detalhe/" + id;
    }
}

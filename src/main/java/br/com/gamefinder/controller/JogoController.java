package br.com.gamefinder.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.gamefinder.model.Jogo;
import br.com.gamefinder.repository.GeneroRepository;
import br.com.gamefinder.repository.JogoRepository;

@Controller
@RequestMapping("/jogos")
public class JogoController {

    private final JogoRepository jogoRepo;

    private final GeneroRepository generoRepo;

    JogoController(JogoRepository jogoRepo, GeneroRepository generoRepo) {
        this.jogoRepo = jogoRepo;
        this.generoRepo = generoRepo;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) String busca, Model model) {
        if (busca != null && !busca.isBlank()) {
            model.addAttribute("jogos", jogoRepo.findByTituloContainingIgnoreCase(busca));
        } else {
            model.addAttribute("jogos", jogoRepo.findAll());
        }
        model.addAttribute("busca", busca);
        return "jogos/lista";
    }

    @GetMapping("/novo")
    public String formNovo(Model model) {
        model.addAttribute("jogo", new Jogo());
        model.addAttribute("generos", generoRepo.findAll());
        return "jogos/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Jogo jogo) {
        jogoRepo.save(jogo);
        return "redirect:/jogos";
    }

    @GetMapping("/editar/{id}")
    public String formEditar(@PathVariable Long id, Model model) {
        model.addAttribute("jogo", jogoRepo.findById(id).orElseThrow());
        model.addAttribute("generos", generoRepo.findAll());
        return "jogos/form";
    }

    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id) {
        jogoRepo.deleteById(id);
        return "redirect:/jogos";
    }
}
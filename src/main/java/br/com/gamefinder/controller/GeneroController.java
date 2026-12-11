package br.com.gamefinder.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.gamefinder.model.Genero;
import br.com.gamefinder.repository.GeneroRepository;

@Controller
@RequestMapping("/generos")
public class GeneroController {

    private final GeneroRepository repo;

    GeneroController(GeneroRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) String busca, Model model) {
        if (busca != null && !busca.isBlank()) {
            model.addAttribute("generos", repo.findByNomeContainingIgnoreCase(busca));
        } else {
            model.addAttribute("generos", repo.findAll());
        }
        model.addAttribute("busca", busca);
        return "generos/lista";
    }

    @GetMapping("/novo")
    public String formNovo(Model model) {
        model.addAttribute("genero", new Genero());
        return "generos/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Genero genero) {
        repo.save(genero);
        return "redirect:/generos";
    }

    @GetMapping("/editar/{id}")
    public String formEditar(@PathVariable Long id, Model model) {
        model.addAttribute("genero", repo.findById(id).orElseThrow());
        return "generos/form";
    }

    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/generos";
    }
}
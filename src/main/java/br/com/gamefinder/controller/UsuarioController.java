package br.com.gamefinder.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.gamefinder.model.Usuario;
import br.com.gamefinder.repository.JogoRepository;
import br.com.gamefinder.repository.UsuarioRepository;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private JogoRepository jogoRepo;

    @GetMapping
    public String listar(@RequestParam(required = false) String busca, Model model) {
        if (busca != null && !busca.isBlank()) {
            model.addAttribute("usuarios", usuarioRepo.findByNomeContainingIgnoreCaseOrUsernameContainingIgnoreCase(busca, busca));
        } else {
            model.addAttribute("usuarios", usuarioRepo.findAll());
        }
        model.addAttribute("busca", busca);
        return "usuarios/lista";
    }

    @GetMapping("/novo")
    public String formNovo(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("todosJogos", jogoRepo.findAll());
        return "usuarios/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Usuario usuario) {
        if (usuario.getId() != null) {
            Usuario existente = usuarioRepo.findById(usuario.getId()).orElseThrow();
            usuario.setJogosJogados(existente.getJogosJogados());
        }
        usuarioRepo.save(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String formEditar(@PathVariable Long id, Model model) {
        model.addAttribute("usuario", usuarioRepo.findById(id).orElseThrow());
        model.addAttribute("todosJogos", jogoRepo.findAll());
        return "usuarios/form";
    }

    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id) {
        usuarioRepo.deleteById(id);
        return "redirect:/usuarios";
    }
}
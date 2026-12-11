package br.com.gamefinder.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.gamefinder.model.Jogo;
import br.com.gamefinder.model.Jogou;
import br.com.gamefinder.model.Usuario;
import br.com.gamefinder.repository.JogoRepository;
import br.com.gamefinder.repository.UsuarioRepository;

@Controller
@RequestMapping("/relacionamentos")
public class RelacionamentoController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private JogoRepository jogoRepo;

    @GetMapping
    public String abrirPagina(Model model) {
        model.addAttribute("usuarios", usuarioRepo.findAll());
        model.addAttribute("jogos", jogoRepo.findAll());
        return "relacionamentos/form";
    }

    @PostMapping("/jogou")
    public String registrarJogou(
            @RequestParam Long usuarioId,
            @RequestParam Long jogoId,
            @RequestParam(required = false) Double nota,
            @RequestParam(defaultValue = "JOGANDO") String status,
            @RequestParam(required = false) String review) {

        Usuario usuario = usuarioRepo.findById(usuarioId).orElseThrow();
        Jogo jogo = jogoRepo.findById(jogoId).orElseThrow();

        usuario.getJogosJogados().removeIf(j -> j.getJogo().getId().equals(jogo.getId()));

        Jogou rel = new Jogou();
        rel.setJogo(jogo);
        rel.setNota(nota);
        rel.setStatus(status);
        rel.setReview(review);
        rel.setData(LocalDate.now());

        usuario.getJogosJogados().add(rel);
        usuarioRepo.save(usuario);
        return "redirect:/relacionamentos?sucesso";
    }

    @PostMapping("/remover-jogou")
    public String removerJogou(@RequestParam Long usuarioId, @RequestParam Long jogoId) {
        Usuario usuario = usuarioRepo.findById(usuarioId).orElseThrow();
        usuario.getJogosJogados().removeIf(j -> j.getJogo().getId().equals(jogoId));
        usuarioRepo.save(usuario);
        return "redirect:/relacionamentos?sucesso";
    }

    @PostMapping("/quer-jogar")
    public String registrarQuerJogar(@RequestParam Long usuarioId, @RequestParam Long jogoId) {
        Usuario usuario = usuarioRepo.findById(usuarioId).orElseThrow();
        Jogo jogo = jogoRepo.findById(jogoId).orElseThrow();

        boolean jaExiste = usuario.getQuerJogar().stream().anyMatch(j -> j.getId().equals(jogo.getId()));
        if (!jaExiste) {
            usuario.getQuerJogar().add(jogo);
            usuarioRepo.save(usuario);
        }
        return "redirect:/relacionamentos?sucesso";
    }

    @PostMapping("/remover-quer-jogar")
    public String removerQuerJogar(@RequestParam Long usuarioId, @RequestParam Long jogoId) {
        Usuario usuario = usuarioRepo.findById(usuarioId).orElseThrow();
        usuario.getQuerJogar().removeIf(j -> j.getId().equals(jogoId));
        usuarioRepo.save(usuario);
        return "redirect:/relacionamentos?sucesso";
    }
}
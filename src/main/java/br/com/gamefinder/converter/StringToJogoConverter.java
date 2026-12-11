package br.com.gamefinder.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import br.com.gamefinder.model.Jogo;
import br.com.gamefinder.repository.JogoRepository;

@Component
public class StringToJogoConverter implements Converter<String, Jogo> {

    private final JogoRepository repo;

    StringToJogoConverter(JogoRepository repo) {
        this.repo = repo;
    }

    @Override
    public Jogo convert(String source) {
        if (source == null || source.isEmpty()) return null;
        return repo.findById(Long.parseLong(source)).orElse(null);
    }
}
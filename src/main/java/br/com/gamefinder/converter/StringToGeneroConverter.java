package br.com.gamefinder.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import br.com.gamefinder.model.Genero;
import br.com.gamefinder.repository.GeneroRepository;

@Component
public class StringToGeneroConverter implements Converter<String, Genero> {

    private final GeneroRepository repo;

    StringToGeneroConverter(GeneroRepository repo) {
        this.repo = repo;
    }

    @Override
    public Genero convert(String source) {
        if (source == null || source.isEmpty()) return null;
        return repo.findById(Long.parseLong(source)).orElse(null);
    }
}
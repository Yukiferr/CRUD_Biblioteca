package com.example.bibliotecaDoYuki.services;

import com.example.bibliotecaDoYuki.models.Livro;
import com.example.bibliotecaDoYuki.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public Livro salvar(Livro livro) {
        return livroRepository.save(livro);
    }

    public List<Livro> buscarTodos() {
        return livroRepository.findAll();
    }

    public Livro buscarPorId(Long id) {
        return livroRepository.findById(id).get();
    }

    public Livro atualizar(Long id, Livro livro) {
        Optional<Livro> livroOptional = livroRepository.findById(id);

        if (livroOptional.isPresent()) {
            Livro livroExistente = livroOptional.get();

            livroExistente.setTitulo(livro.getTitulo());
            livroExistente.setAutor(livro.getAutor());
            livroExistente.setAnoPublicacao(livro.getAnoPublicacao());
            return livroRepository.save(livroExistente);
        } else {
            throw new RuntimeException("Livro não encontrado");
        }
    }

    public void deletar(Long id) {
        livroRepository.deleteById(id);
    }
}

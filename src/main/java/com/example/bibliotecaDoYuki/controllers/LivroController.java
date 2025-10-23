package com.example.bibliotecaDoYuki.controllers;

import com.example.bibliotecaDoYuki.models.Livro;
import com.example.bibliotecaDoYuki.services.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/livros")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @GetMapping
    public List<Livro> buscarTodos(){
        return livroService.buscarTodos();
    }

    @GetMapping("/{id}")
    public Livro buscarPorId(@PathVariable Long id){
        return livroService.buscarPorId(id);
    }

    @PostMapping
    public Livro salvar(@RequestBody Livro livro){
        return livroService.salvar(livro);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        livroService.deletar(id);
    }

    @PutMapping
    public Livro atualizar(@PathVariable Long id, @RequestBody Livro livroAtualizado){
        return livroService.atualizar(id, livroAtualizado);
    }
}

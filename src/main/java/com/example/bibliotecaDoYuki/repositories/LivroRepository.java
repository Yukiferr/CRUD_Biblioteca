package com.example.bibliotecaDoYuki.repositories;

import com.example.bibliotecaDoYuki.models.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {

}

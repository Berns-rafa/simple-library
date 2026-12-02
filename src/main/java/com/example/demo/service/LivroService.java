
package com.example.demo.service;

import com.example.demo.model.Livro;
import com.example.demo.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public Optional<Livro> buscarPorCodigo(Long codigo) {
        return livroRepository.findById(codigo);
    }

    public Livro cadastrar(Livro livro) {
        return livroRepository.save(livro);
    }

    public Optional<Livro> atualizar(Long codigo, Livro dadosAtualizados) {
        return livroRepository.findById(codigo).map(livro -> {
            livro.setNome(dadosAtualizados.getNome());
            livro.setAutor(dadosAtualizados.getAutor());
            livro.setAnoPublicacao(dadosAtualizados.getAnoPublicacao());

            return livroRepository.save(livro);
        });
    }

    public boolean excluir(Long codigo) {
        if (!livroRepository.existsById(codigo)) {
            return false;
        }

        livroRepository.deleteById(codigo);
        return true;
    }
}

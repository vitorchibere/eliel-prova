package com.prova.vitor.service;

import com.prova.vitor.entity.Produto;
import com.prova.vitor.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto criarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    public Produto buscarProdutoId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public Produto atualizarProduto(Long id, Produto produto) {
        Produto entity = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        entity.setDescricao(produto.getDescricao());
        entity.setNome(produto.getNome());
        entity.setStatusProduto(produto.getStatusProduto());
        entity.setPrecoUnitario(produto.getPrecoUnitario());

        return produtoRepository.save(entity);
    }

    public void deletarProduto(Long id) {
        Produto entity = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        produtoRepository.delete(entity);
    }
}
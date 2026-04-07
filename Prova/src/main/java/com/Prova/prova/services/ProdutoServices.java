package com.Prova.prova.services;

import com.Prova.prova.entity.Produto; import com.Prova.prova.repositories.ProdutoRepository; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.stereotype.Service;

import java.util.List;

@Service public class ProdutoServices {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto criarProduto(Produto produto){
        return produtoRepository.save(produto);
    }

    public List<Produto> listar(){
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id){
        return produtoRepository.findById(id).get();
    }


    public void deletarPorid(Long id){
        produtoRepository.deleteById(id);
    }

    public Produto atualizarProduto(Long id,Produto produto){
        Produto novoProduto = produtoRepository.findById(id).get();
        novoProduto.setNome(produto.getNome());
        novoProduto.setDescricao(produto.getDescricao());
        novoProduto.setPreco(produto.getPreco());
        novoProduto.setStatus_produto(produto.getStatus_produto());
        return produtoRepository.save(novoProduto);
    }
}
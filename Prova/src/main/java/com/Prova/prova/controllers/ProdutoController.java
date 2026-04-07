package com.Prova.prova.controllers;

import com.Prova.prova.entity.Produto; import com.Prova.prova.services.ProdutoServices; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/produto") public class ProdutoController { @Autowired private ProdutoServices produtoServices;

    public ProdutoController(ProdutoServices produtoServices ) {
        this.produtoServices = produtoServices;
    }

    @PostMapping
    public Produto criarProduto(@RequestBody Produto produto){
        return produtoServices.criarProduto(produto);
    }

    @GetMapping
    public List<Produto> listar(){
        return produtoServices.listar();
    }

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id){
        return produtoServices.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletarPorid(@PathVariable Long id){
        produtoServices.deletarPorid(id);
    }

    @PutMapping
    public Produto atualizarProduto(@PathVariable Long id, @RequestBody Produto produto){
        Produto produtoexistente = produtoServices.buscarPorId(id);

        if(produtoexistente != null) {
            produtoexistente.setNome(produto.getNome());
            produtoexistente.setDescricao(produto.getDescricao());
            produtoexistente.setPreco(produto.getPreco());
            produtoexistente.setStatus_produto(produto.getStatus_produto());
            return produtoServices.criarProduto(produtoexistente);
        }
        return null;
    }
}
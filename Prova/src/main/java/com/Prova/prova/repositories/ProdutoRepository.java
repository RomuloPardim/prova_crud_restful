package com.Prova.prova.repositories;

import com.Prova.prova.entity.Produto; import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository <Produto, Long> { }
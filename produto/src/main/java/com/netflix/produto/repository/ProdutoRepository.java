package com.netflix.produto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.netflix.produto.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
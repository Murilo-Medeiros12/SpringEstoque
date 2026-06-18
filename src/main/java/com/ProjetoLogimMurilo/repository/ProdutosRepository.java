package com.ProjetoLogimMurilo.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.ProjetoLogimMurilo.entity.Produtos;


public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

}
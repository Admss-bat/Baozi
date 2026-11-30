package com.baozi.demo.repository;

import org.springframework.stereotype.Repository;

import com.baozi.demo.dao.AbstractDao;
import com.baozi.demo.dao.ProdutoDao;
import com.baozi.demo.entity.Produto;

@Repository
public class ProdutoRepository extends AbstractDao<Produto, Long> implements ProdutoDao{

}
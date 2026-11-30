package com.baozi.demo.repository;

import org.springframework.stereotype.Repository;

import com.baozi.demo.dao.AbstractDao;
import com.baozi.demo.dao.PedidoDao;
import com.baozi.demo.entity.Pedido;

@Repository
public class PedidoRepository extends AbstractDao<Pedido, Long> implements PedidoDao{

}

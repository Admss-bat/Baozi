package com.baozi.demo.repository;

import org.springframework.stereotype.Repository;

import com.baozi.demo.dao.AbstractDao;
import com.baozi.demo.dao.ClienteDao;
import com.baozi.demo.entity.Cliente;

@Repository
public class ClienteRepository extends AbstractDao<Cliente, Long> implements ClienteDao{

}
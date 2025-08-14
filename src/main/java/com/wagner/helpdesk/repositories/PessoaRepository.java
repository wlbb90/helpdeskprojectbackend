package com.wagner.helpdesk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wagner.helpdesk.domain.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Integer>{

}

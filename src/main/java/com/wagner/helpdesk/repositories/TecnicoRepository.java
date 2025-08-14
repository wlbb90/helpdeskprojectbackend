package com.wagner.helpdesk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wagner.helpdesk.domain.Tecnico;

public interface TecnicoRepository extends JpaRepository<Tecnico, Integer>{

}

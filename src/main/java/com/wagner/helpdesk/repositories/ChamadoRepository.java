package com.wagner.helpdesk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wagner.helpdesk.domain.Chamado;

public interface ChamadoRepository extends JpaRepository<Chamado, Integer>{

}

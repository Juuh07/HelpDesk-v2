package com.julia.helpdesk.repository;

import com.julia.helpdesk.model.Chamado;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ChamadoRepository extends MongoRepository<Chamado, String> {
}
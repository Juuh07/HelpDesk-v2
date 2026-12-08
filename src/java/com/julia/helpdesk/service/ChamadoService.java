package com.julia.helpdesk.service;

import com.julia.helpdesk.model.Chamado;
import com.julia.helpdesk.repository.ChamadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChamadoService {

    private final ChamadoRepository repository;

    public ChamadoService(ChamadoRepository repository) {
        this.repository = repository;
    }

    public List<Chamado> listar() {
        return repository.findAll();
    }

    public Chamado buscarPorId(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Chamado não encontrado: " + id));
    }

    public Chamado salvar(Chamado chamado) {
        return repository.save(chamado);
    }

    public void excluir(String id) {
        repository.deleteById(id);
    }
}
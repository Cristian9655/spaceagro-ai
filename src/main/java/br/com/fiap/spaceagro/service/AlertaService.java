package br.com.fiap.spaceagro.service;

import br.com.fiap.spaceagro.entity.Alerta;
import br.com.fiap.spaceagro.entity.Fazenda;
import br.com.fiap.spaceagro.repository.AlertaRepository;
import br.com.fiap.spaceagro.repository.FazendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertaService {

    @Autowired
    private AlertaRepository repository;

    @Autowired
    private FazendaRepository fazendaRepository;

    public Alerta create(Alerta alerta) {

        Long fazendaId = alerta.getFazenda().getId();

        Fazenda fazenda = fazendaRepository.findById(fazendaId)
                .orElseThrow(() ->
                        new RuntimeException("Fazenda não encontrada"));

        alerta.setFazenda(fazenda);

        return repository.save(alerta);
    }

    public List<Alerta> findAll() {
        return repository.findAll();
    }

    public Alerta findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Alerta não encontrado"));
    }

    public Alerta update(Long id, Alerta alerta) {

        Alerta entity = findById(id);

        entity.setTitulo(alerta.getTitulo());
        entity.setDescricao(alerta.getDescricao());
        entity.setSeveridade(alerta.getSeveridade());
        entity.setStatus(alerta.getStatus());

        if (alerta.getFazenda() != null) {

            Long fazendaId = alerta.getFazenda().getId();

            Fazenda fazenda = fazendaRepository.findById(fazendaId)
                    .orElseThrow(() ->
                            new RuntimeException("Fazenda não encontrada"));

            entity.setFazenda(fazenda);
        }

        return repository.save(entity);
    }

    public void delete(Long id) {

        findById(id);

        repository.deleteById(id);
    }
}
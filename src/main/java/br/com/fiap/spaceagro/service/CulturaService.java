package br.com.fiap.spaceagro.service;

import br.com.fiap.spaceagro.entity.Cultura;
import br.com.fiap.spaceagro.entity.Fazenda;
import br.com.fiap.spaceagro.repository.CulturaRepository;
import br.com.fiap.spaceagro.repository.FazendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CulturaService {

    @Autowired
    private CulturaRepository repository;

    @Autowired
    private FazendaRepository fazendaRepository;

    public Cultura create(Cultura cultura) {

        Long fazendaId = cultura.getFazenda().getId();

        Fazenda fazenda = fazendaRepository.findById(fazendaId)
                .orElseThrow(() ->
                        new RuntimeException("Fazenda não encontrada"));

        cultura.setFazenda(fazenda);

        return repository.save(cultura);
    }

    public List<Cultura> findAll() {
        return repository.findAll();
    }

    public Cultura findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Cultura não encontrada"));
    }

    public Cultura update(Long id, Cultura cultura) {

        Cultura entity = findById(id);

        entity.setNome(cultura.getNome());
        entity.setTipo(cultura.getTipo());
        entity.setAreaPlantada(cultura.getAreaPlantada());
        entity.setStatus(cultura.getStatus());

        if (cultura.getFazenda() != null) {

            Long fazendaId = cultura.getFazenda().getId();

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
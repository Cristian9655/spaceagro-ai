package br.com.fiap.spaceagro.service;

import br.com.fiap.spaceagro.entity.Fazenda;
import br.com.fiap.spaceagro.entity.Usuario;
import br.com.fiap.spaceagro.repository.FazendaRepository;
import br.com.fiap.spaceagro.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FazendaService {

    @Autowired
    private FazendaRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Fazenda create(Fazenda fazenda) {

        Long usuarioId = fazenda.getUsuario().getId();

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado"));

        fazenda.setUsuario(usuario);

        return repository.save(fazenda);
    }

    public List<Fazenda> findAll() {
        return repository.findAll();
    }

    public Fazenda findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Fazenda não encontrada"));
    }

    public Fazenda update(Long id, Fazenda fazenda) {

        Fazenda entity = findById(id);

        entity.setNome(fazenda.getNome());
        entity.setLocalizacao(fazenda.getLocalizacao());
        entity.setAreaHectares(fazenda.getAreaHectares());

        if (fazenda.getUsuario() != null) {

            Long usuarioId = fazenda.getUsuario().getId();

            Usuario usuario = usuarioRepository.findById(usuarioId)
                    .orElseThrow(() ->
                            new RuntimeException("Usuário não encontrado"));

            entity.setUsuario(usuario);
        }

        return repository.save(entity);
    }

    public void delete(Long id) {

        findById(id);

        repository.deleteById(id);
    }

}
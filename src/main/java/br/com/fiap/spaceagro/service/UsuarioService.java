package br.com.fiap.spaceagro.service;

import br.com.fiap.spaceagro.entity.Usuario;
import br.com.fiap.spaceagro.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public Usuario create(Usuario usuario) {
        return repository.save(usuario);
    }

    public List<Usuario> findAll() {
        return repository.findAll();
    }

    public Usuario findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado"));
    }

    public Usuario update(Long id, Usuario usuario) {
        Usuario entity = findById(id);

        entity.setNome(usuario.getNome());
        entity.setEmail(usuario.getEmail());
        entity.setSenha(usuario.getSenha());
        entity.setTelefone(usuario.getTelefone());

        return repository.save(entity);
    }

    public void delete(Long id) {
        findById(id);

        repository.deleteById(id);
    }
}
package br.com.fiap.spaceagro.repository;

import br.com.fiap.spaceagro.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
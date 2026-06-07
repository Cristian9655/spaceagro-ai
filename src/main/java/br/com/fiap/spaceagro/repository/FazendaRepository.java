package br.com.fiap.spaceagro.repository;

import br.com.fiap.spaceagro.entity.Fazenda;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FazendaRepository extends JpaRepository<Fazenda, Long> {
}
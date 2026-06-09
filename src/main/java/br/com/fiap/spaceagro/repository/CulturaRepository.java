package br.com.fiap.spaceagro.repository;

import br.com.fiap.spaceagro.entity.Cultura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CulturaRepository extends JpaRepository<Cultura, Long> {
}
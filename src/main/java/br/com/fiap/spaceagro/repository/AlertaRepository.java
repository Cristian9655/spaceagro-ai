package br.com.fiap.spaceagro.repository;

import br.com.fiap.spaceagro.entity.Alerta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {
}
package com.folhapagamento.domain.repositories;

import com.folhapagamento.domain.entities.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CargoRepository extends JpaRepository<Cargo, Long> {
}
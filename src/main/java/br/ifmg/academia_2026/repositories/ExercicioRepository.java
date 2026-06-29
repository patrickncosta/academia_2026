package br.ifmg.academia_2026.repositories;

import br.ifmg.academia_2026.entities.Exercicio;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExercicioRepository extends JpaRepository<Exercicio, Long> {

    Page<Exercicio> findByTreinoId(Long treinoId, Pageable pageable);
}

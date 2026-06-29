package br.ifmg.academia_2026.repositories;

import br.ifmg.academia_2026.entities.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    Optional<Matricula> findByAlunoId(Long alunoId);

    boolean existsByAlunoId(Long alunoId);
}

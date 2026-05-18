package br.com.erikyl.spring_boot_essentials.database.repository;

import br.com.erikyl.spring_boot_essentials.database.model.ExerciciosEntity;
import br.com.erikyl.spring_boot_essentials.database.model.TreinosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ITreinosRepository extends JpaRepository<TreinosEntity, Integer> {

    Optional<TreinosEntity> findByNomeAndAlunoId(String nome, Integer alunoId);
}

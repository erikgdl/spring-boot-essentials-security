package br.com.erikyl.spring_boot_essentials.database.repository;

import br.com.erikyl.spring_boot_essentials.database.model.ExerciciosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IExerciciosRepository extends JpaRepository<ExerciciosEntity, Integer> {

    List<ExerciciosEntity> findAllByGrupoMuscularIgnoreCase(String grupoMuscular);

    // Faz a mesma coisa que o de cima!!!!
    @Query(value = "SELECT e FROM ExerciciosEntity e WHERE UPPER(e.grupoMuscular) = UPPER(:grupoMuscular)")
    List<ExerciciosEntity> findAllByGrupoMuscular(@Param("grupoMuscular") String grupoMuscular);

    @Query(value = """
        SELECT e
        FROM ExerciciosEntity e
        WHERE UPPER(e.grupoMuscular) = UPPER(:grupoMuscular)
    """)
    List<ExerciciosEntity> findAllByGrupoMuscularJpql(@Param("grupoMuscular") String grupoMuscular);

    @NativeQuery(value = """
        SELECT e
        FROM exercicios e
        WHERE UPPER(e.grupo_muscular) = UPPER(:grupoMuscular)
    """)
    List<ExerciciosEntity> findAllByGrupoMuscularNative(@Param("grupoMuscular") String grupoMuscular);
}

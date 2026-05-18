package br.com.erikyl.spring_boot_essentials.database.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "exercicios")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class ExerciciosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String nome;
    @Column(name = "grupo_muscular" ,nullable = false)
    private String grupoMuscular;

}

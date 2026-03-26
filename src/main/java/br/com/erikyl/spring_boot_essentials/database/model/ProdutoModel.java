package br.com.erikyl.spring_boot_essentials.database.model;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProdutoModel {

    private Integer id;
    private String nome;
    private BigDecimal preco;
    private Integer quantidade;
}

package br.com.erikyl.spring_boot_essentials.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequestDto {

    @NotBlank
    private String email;
    @NotBlank
    private String senha;

}

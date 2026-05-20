package br.com.erikyl.spring_boot_essentials.service;

import br.com.erikyl.spring_boot_essentials.config.TokenProvider;
import br.com.erikyl.spring_boot_essentials.database.model.AlunosEntity;
import br.com.erikyl.spring_boot_essentials.database.model.RolesEntity;
import br.com.erikyl.spring_boot_essentials.database.repository.IAlunosRepository;
import br.com.erikyl.spring_boot_essentials.database.repository.IRolesRepository;
import br.com.erikyl.spring_boot_essentials.dto.LoginRequestDto;
import br.com.erikyl.spring_boot_essentials.dto.RegisterRequestDto;
import br.com.erikyl.spring_boot_essentials.dto.TokenResponseDTO;
import br.com.erikyl.spring_boot_essentials.enums.RoleTypeEnum;
import br.com.erikyl.spring_boot_essentials.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final IAlunosRepository alunosRepository;
    private final IRolesRepository rolesRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final TokenProvider tokenProvider;

    @Value("${jwt.expiration}")
    private long expirationTime;

    public void registrer(RegisterRequestDto dto) throws BadRequestException {
        AlunosEntity aluno = alunosRepository.findByEmail(dto.getEmail())
                .orElse(null);

        if (aluno != null) {
            throw new BadRequestException("Aluno já cadastrado com este e-mail");
        }

        RolesEntity role = rolesRepository.findByNome(RoleTypeEnum.ROLE_ALUNO.name())
                        .orElseGet(()-> rolesRepository.save(RolesEntity.builder()
                                .nome(RoleTypeEnum.ROLE_ALUNO.name())
                                .build()));


        alunosRepository.save(AlunosEntity.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .roles(Set.of(role))
                        .senha(passwordEncoder.encode(dto.getSenha()))
                .build());
    }

    public TokenResponseDTO login(LoginRequestDto dto) throws Exception {
        try {
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getSenha()));
            String token = tokenProvider.gerarToken(authentication);
            // authentication provider -> userdetailsservice -> se sim -> autenticado
            return new TokenResponseDTO(token, expirationTime);
        } catch (BadCredentialsException e) {
            throw new BadRequestException("Credenciais inválidas");
        } catch (Exception e) {
            throw e;
        }
    }
}

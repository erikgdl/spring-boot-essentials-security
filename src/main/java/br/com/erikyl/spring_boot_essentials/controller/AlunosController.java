package br.com.erikyl.spring_boot_essentials.controller;

import br.com.erikyl.spring_boot_essentials.dto.AlunosDto;
import br.com.erikyl.spring_boot_essentials.database.model.AvaliacoesFisicasEntity;
import br.com.erikyl.spring_boot_essentials.exception.BadRequestException;
import br.com.erikyl.spring_boot_essentials.exception.NotFoundException;
import br.com.erikyl.spring_boot_essentials.service.AlunosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("v1/alunos")
@RequiredArgsConstructor
@Validated
public class AlunosController {

    private final AlunosService alunosService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarAluno(@Valid @RequestBody AlunosDto alunosDto) throws BadRequestException {
        alunosService.criarAluno(alunosDto);
    }

    @PreAuthorize("#alunoId == authentication.principal.id or hasRole('ADMIN')")
    @GetMapping("/{alunoId}/avaliacao")
    public AvaliacoesFisicasEntity getAvaliacaoFisica(@PathVariable Integer alunoId) throws NotFoundException {
        return alunosService.getAvaliacoesFisicas(alunoId);
    }

    @DeleteMapping("/{alunoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerAluno(@PathVariable Integer alunoId) throws Exception {
        alunosService.deletarAluno(alunoId);
    }

}

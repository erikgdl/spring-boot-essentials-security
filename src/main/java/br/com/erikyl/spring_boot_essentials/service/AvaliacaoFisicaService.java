package br.com.erikyl.spring_boot_essentials.service;

import br.com.erikyl.spring_boot_essentials.database.model.AlunosEntity;
import br.com.erikyl.spring_boot_essentials.database.model.AvaliacoesFisicasEntity;
import br.com.erikyl.spring_boot_essentials.database.repository.IAlunosRepository;
import br.com.erikyl.spring_boot_essentials.database.repository.IAvaliacoesFisicasRepository;
import br.com.erikyl.spring_boot_essentials.dto.AvaliacaoFisicaDto;
import br.com.erikyl.spring_boot_essentials.dto.AvaliacoesFisicasProjection;
import br.com.erikyl.spring_boot_essentials.exception.BadRequestException;
import br.com.erikyl.spring_boot_essentials.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AvaliacaoFisicaService {

    private final IAlunosRepository alunosRepository;
    private final IAvaliacoesFisicasRepository avaliacoesFisicasRepository;

    public void criarAvaliarFisica(AvaliacaoFisicaDto avaliacaoFisicaDto) throws NotFoundException, BadRequestException {
        AlunosEntity aluno =  alunosRepository.findById(avaliacaoFisicaDto.getAlunoId())
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        AvaliacoesFisicasEntity avaliacoesFisica = aluno.getAvaliacaoFisica();
        if (avaliacoesFisica != null) {
            throw new BadRequestException("Avaliação fisica já cadastrada para esse aluno");
        }

        avaliacoesFisica = AvaliacoesFisicasEntity.builder()
                .peso(avaliacaoFisicaDto.getPeso())
                .altura(avaliacaoFisicaDto.getAltura())
                .percentualGorduraCorporal(avaliacaoFisicaDto.getPercentualGorduraCorporal())
                .build();

        aluno.setAvaliacaoFisica(avaliacoesFisica);
        alunosRepository.save(aluno);
    }

    public List<AvaliacoesFisicasProjection> getAllAvaliacoes() {
        return avaliacoesFisicasRepository.getAllAvaliacoes();
    }

    public Page<AvaliacoesFisicasProjection> getAllAvaliacoesPageable(Integer page, Integer size) {
        return avaliacoesFisicasRepository.getAllAvaliacoesPageable(PageRequest.of(page,size));
    }


}


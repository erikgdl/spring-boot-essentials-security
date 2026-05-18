package br.com.erikyl.spring_boot_essentials.service;

import br.com.erikyl.spring_boot_essentials.database.model.AlunosEntity;
import br.com.erikyl.spring_boot_essentials.database.model.AvaliacoesFisicasEntity;
import br.com.erikyl.spring_boot_essentials.database.model.TreinosEntity;
import br.com.erikyl.spring_boot_essentials.database.repository.IAlunosRepository;
import br.com.erikyl.spring_boot_essentials.database.repository.IAvaliacoesFisicasRepository;
import br.com.erikyl.spring_boot_essentials.database.repository.ITreinosRepository;
import br.com.erikyl.spring_boot_essentials.dto.AlunosDto;
import br.com.erikyl.spring_boot_essentials.dto.AvaliacaoFisicaDto;
import br.com.erikyl.spring_boot_essentials.exception.BadRequestException;
import br.com.erikyl.spring_boot_essentials.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunosService {

    private final IAvaliacoesFisicasRepository avaliacoesFisicasRepository;
    private final ITreinosRepository treinosRepository;
    private final IAlunosRepository alunosRepository;

    public void criarAluno(AlunosDto alunosDto) throws BadRequestException {
        AlunosEntity aluno = alunosRepository.findByEmail(alunosDto.getEmail())
                .orElse(null);

        if (aluno != null) {
            throw new BadRequestException("Aluno já cadastrado com este e-mail");
        }

        alunosRepository.save(AlunosEntity.builder()
                .nome(alunosDto.getNome())
                .email(alunosDto.getEmail())
                .build());
    }

    public AvaliacoesFisicasEntity getAvaliacoesFisicas(Integer alunosId) throws NotFoundException {
        AlunosEntity aluno = alunosRepository.findById(alunosId)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        AvaliacoesFisicasEntity avaliacao = aluno.getAvaliacaoFisica();
        if (avaliacao == null) {
            throw new NotFoundException("Avaliação física não encontrada parar este aluno");
        }

        return avaliacao;
    }

    @Transactional(rollbackFor = Exception.class)
    public void deletarAluno(Integer alunoId) throws Exception {
        AlunosEntity aluno = alunosRepository.findById(alunoId)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        //1. deletar treinos do aluno
        List<Integer> treinosAlunoIds = aluno.getTreinos().stream()
                .map(TreinosEntity::getId)
                .toList();

        treinosRepository.deleteAllById(treinosAlunoIds);

        //2. deletar o aluno
        alunosRepository.deleteById(alunoId);

        //3. deletar avaliação física
        avaliacoesFisicasRepository.deleteById(aluno.getAvaliacaoFisica().getId());
    }
}


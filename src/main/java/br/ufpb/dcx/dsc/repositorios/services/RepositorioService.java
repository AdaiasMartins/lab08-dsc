package br.ufpb.dcx.dsc.repositorios.services;

import br.ufpb.dcx.dsc.repositorios.exceptions.BusinessException;
import br.ufpb.dcx.dsc.repositorios.exceptions.ItemNotFoundException;
import br.ufpb.dcx.dsc.repositorios.models.Organizacao;
import br.ufpb.dcx.dsc.repositorios.models.Repositorio;
import br.ufpb.dcx.dsc.repositorios.repository.OrganizacaoRepository;
import br.ufpb.dcx.dsc.repositorios.repository.RepositorioRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Service
@Validated
public class RepositorioService {

    private final RepositorioRepository repositorioRepository;
    private final OrganizacaoRepository organizacaoRepository;

    public RepositorioService(RepositorioRepository repositorioRepository, OrganizacaoRepository organizacaoRepository){
        this.repositorioRepository = repositorioRepository;
        this.organizacaoRepository = organizacaoRepository;
    }

    public Repositorio getRepositorio(@Min(1) Long id){
        return repositorioRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException("Repositorio " + id + " não encontrado"));
    }

    public List<Repositorio> listRepositorios() {
        return repositorioRepository.findAll();
    }

    @Transactional
    public Repositorio saveRepositorio(@Valid Repositorio r, @Min(1) Long orgId) {
        Organizacao org = organizacaoRepository.findById(orgId)
                .orElseThrow(() -> new ItemNotFoundException("Organizacao " + orgId + " não encontrada"));
        if (r.getNome() == null || r.getNome().isBlank()) {
            throw new BusinessException("nome do repositório é obrigatório");
        }
        r.setOrganizacao(org);
        return repositorioRepository.save(r);
    }

    @Transactional
    public void deleteRepositorio(@Min(1) Long id) {
        Repositorio repo = repositorioRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException("Repositorio " + id + " não encontrado"));
        repositorioRepository.delete(repo);
    }

    @Transactional
    public Repositorio updateRepositorio(@Min(1) Long id, @Valid Repositorio rUpdated) {
        Repositorio toUpdate = repositorioRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException("Repositorio " + id + " não encontrado"));
        if (rUpdated.getNome() == null || rUpdated.getNome().isBlank()) {
            throw new BusinessException("nome do repositório é obrigatório");
        }
        toUpdate.setIsPrivate(rUpdated.getIsPrivate());
        toUpdate.setNome(rUpdated.getNome());
        return repositorioRepository.save(toUpdate);
    }
}

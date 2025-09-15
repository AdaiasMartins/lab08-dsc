package br.ufpb.dcx.dsc.repositorios.services;

import br.ufpb.dcx.dsc.repositorios.exceptions.BusinessException;
import br.ufpb.dcx.dsc.repositorios.exceptions.ItemNotFoundException;
import br.ufpb.dcx.dsc.repositorios.models.Organizacao;
import br.ufpb.dcx.dsc.repositorios.models.User;
import br.ufpb.dcx.dsc.repositorios.repository.OrganizacaoRepository;
import br.ufpb.dcx.dsc.repositorios.repository.UserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Service
@Validated
public class OrganizacaoService {

    private final OrganizacaoRepository organizacaoRepository;
    private final UserRepository userRepository;

    public OrganizacaoService(UserRepository userRepository, OrganizacaoRepository organizacaoRepository){
        this.organizacaoRepository = organizacaoRepository;
        this.userRepository = userRepository;
    }

    public List<Organizacao> listOrganizacoes() {
        return organizacaoRepository.findAll();
    }

    public Organizacao getOrganizacao(@Min(1) Long orgId) {
        return organizacaoRepository.findById(orgId)
                .orElseThrow(() -> new ItemNotFoundException("Organizacao " + orgId + " não encontrada"));
    }

    @Transactional
    public Organizacao createOrganizacao(@Valid Organizacao org, @Min(1) Long userId){
        User u = userRepository.findById(userId)
                .orElseThrow(() -> new ItemNotFoundException("User " + userId + " não encontrado"));

        if (org.getNome() == null || org.getNome().isBlank()) {
            throw new BusinessException("nome da organização é obrigatório");
        }

        Organizacao saved = organizacaoRepository.save(org);
        u.getOrganizacaos().add(saved);
        userRepository.save(u);
        return saved;
    }

    @Transactional
    public Organizacao updateOrganizacao(@Min(1) Long orgId, @Valid Organizacao o) {
        Organizacao org = organizacaoRepository.findById(orgId)
                .orElseThrow(() -> new ItemNotFoundException("Organizacao " + orgId + " não encontrada"));

        if (o.getNome() == null || o.getNome().isBlank()) {
            throw new BusinessException("nome da organização é obrigatório");
        }

        org.setNome(o.getNome());
        return organizacaoRepository.save(org);
    }

    @Transactional
    public void deleteOrganizacao(@Min(1) Long orgId) {
        Organizacao o = organizacaoRepository.findById(orgId)
                .orElseThrow(() -> new ItemNotFoundException("Organizacao " + orgId + " não encontrada"));

        o.getUsers().forEach(user -> {
            user.getOrganizacaos().remove(o);
            userRepository.save(user);
        });
        o.getUsers().clear();
        organizacaoRepository.delete(o);
    }
}

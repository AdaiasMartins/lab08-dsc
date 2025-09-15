package br.ufpb.dcx.dsc.repositorios.controller;

import br.ufpb.dcx.dsc.repositorios.dto.OrganizacaoDTO;
import br.ufpb.dcx.dsc.repositorios.models.Organizacao;
import br.ufpb.dcx.dsc.repositorios.services.OrganizacaoService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/api")
@Validated
public class OrganizacaoController {

    private final OrganizacaoService organizacaoService;
    private final ModelMapper modelMapper;

    public OrganizacaoController(OrganizacaoService organizacaoService, ModelMapper modelMapper) {
        this.organizacaoService = organizacaoService;
        this.modelMapper = modelMapper;
    }

    @GetMapping(path = "/organizacao")
    List<OrganizacaoDTO> listOrgs(){
        return organizacaoService.listOrganizacoes()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/organizacao/{orgId}")
    public OrganizacaoDTO getOrganizacao(@Min(1) @PathVariable Long orgId){
        Organizacao org = organizacaoService.getOrganizacao(orgId);
        return convertToDTO(org);
    }

    @PostMapping(path = "/user/{userId}/organizacao")
    OrganizacaoDTO createOrganizacao(@Valid @RequestBody OrganizacaoDTO orgDTO,
                                     @Min(1) @PathVariable Long userId){
        Organizacao o = convertToEntity(orgDTO);
        Organizacao saved = organizacaoService.createOrganizacao(o, userId);
        return convertToDTO(saved);
    }

    @PutMapping("/organizacao/{orgId}")
    public OrganizacaoDTO updateOrganizacao(@Min(1) @PathVariable Long orgId,
                                            @Valid @RequestBody OrganizacaoDTO orgDTO){
        Organizacao o = convertToEntity(orgDTO);
        Organizacao orgUpdated = organizacaoService.updateOrganizacao(orgId, o);
        return convertToDTO(orgUpdated);
    }

    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("/organizacao/{orgId}")
    public void deleteOrganizacao(@Min(1) @PathVariable Long orgId){
        organizacaoService.deleteOrganizacao(orgId);
    }

    private OrganizacaoDTO convertToDTO(Organizacao o) {
        return modelMapper.map(o, OrganizacaoDTO.class);
    }

    private Organizacao convertToEntity(OrganizacaoDTO orgDTO) {
        return modelMapper.map(orgDTO, Organizacao.class);
    }
}

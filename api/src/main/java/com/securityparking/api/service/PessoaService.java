package com.securityparking.api.service;

import com.securityparking.api.exception.ConflictException;
import com.securityparking.api.exception.ResourceNotFoundException;
import com.securityparking.api.model.Pessoa;
import com.securityparking.api.model.Veiculo;
import com.securityparking.api.repository.PessoaRepository;
import com.securityparking.api.repository.RoleRepository;
import com.securityparking.api.repository.VeiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PessoaService {

    private final PessoaRepository repository;
    private final VeiculoRepository veiculoRepository;

    private final RoleRepository roleRepository;

    @Transactional
    public Pessoa salvar(Pessoa pessoa) {
        return repository.save(pessoa);
    }

    public List<Pessoa> listarTodas() {
        return repository.findAll();
    }

    @Transactional
    public Pessoa vincularVeiculo(Long idPessoa, String placa) {
        Pessoa pessoa = repository.findById(idPessoa)
                .orElseThrow(() -> new ResourceNotFoundException("Pessoa não encontrada"));
        
        Veiculo veiculo = veiculoRepository.findById(placa)
                .orElseThrow(() -> new ResourceNotFoundException("Veículo não encontrado"));

        if (pessoa.getVeiculos().contains(veiculo)) {
            throw new ConflictException("Vínculo já existente");
        }

        pessoa.getVeiculos().add(veiculo);
        return repository.save(pessoa);
    }

    @Transactional
    public Pessoa vincularRole(Long idPessoa, Long idRole) {
        Pessoa pessoa = repository.findById(idPessoa)
                .orElseThrow(() -> new ResourceNotFoundException("Pessoa não encontrada"));
        
        com.securityparking.api.model.Role role = roleRepository.findById(idRole)
                .orElseThrow(() -> new ResourceNotFoundException("Role não encontrada"));

        if (pessoa.getRoles().contains(role)) {
            throw new ConflictException("Vínculo já existente");
        }

        pessoa.getRoles().add(role);
        return repository.save(pessoa);
    }

    @Transactional
    public void excluir(Long id) {
        Pessoa pessoa = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pessoa não encontrada"));
        pessoa.setAtivo(false);
        repository.save(pessoa);
    }
}

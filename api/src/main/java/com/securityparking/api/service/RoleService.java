package com.securityparking.api.service;

import com.securityparking.api.dto.RoleRequestDTO;
import com.securityparking.api.dto.RoleResponseDTO;
import com.securityparking.api.model.Role;
import com.securityparking.api.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository repository;

    @Transactional
    public RoleResponseDTO salvar(RoleRequestDTO request) {
        Role role = Role.builder().funcao(request.funcao()).build();
        Role saved = repository.save(role);
        return RoleResponseDTO.fromEntity(saved);
    }

    public List<RoleResponseDTO> listarTodas(int limit) {
        List<Role> roles = repository.findAll();
        if (limit > 0) {
            roles = roles.stream().limit(limit).toList();
        }
        return roles.stream()
            .map(RoleResponseDTO::fromEntity)
            .toList();
    }
}

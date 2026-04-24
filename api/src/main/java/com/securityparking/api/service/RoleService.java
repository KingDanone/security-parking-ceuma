package com.securityparking.api.service;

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
    public Role salvar(Role role) {
        return repository.save(role);
    }

    public List<Role> listarTodas() {
        return repository.findAll();
    }
}

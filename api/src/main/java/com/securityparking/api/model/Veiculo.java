package com.securityparking.api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "veiculos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Veiculo {

    @Id
    private String placa;

    @NotBlank
    @Column(nullable = false)
    private String modelo;

    @ManyToMany(mappedBy = "veiculos")
    @Builder.Default
    private Set<Pessoa> pessoas = new HashSet<>();
}

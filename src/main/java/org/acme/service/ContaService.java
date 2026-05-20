package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.acme.dto.ContaRequestDTO;
import org.acme.entity.Conta;

@ApplicationScoped
public class ContaService {

    @Transactional
    public Conta criarConta(ContaRequestDTO contaRequestDTO) {
        Conta conta = new Conta(contaRequestDTO.email());
        conta.persist();
        return conta;
    }
}

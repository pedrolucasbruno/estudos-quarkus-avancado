package org.acme.resource;

import io.quarkus.logging.Log;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.acme.dto.ContaRequestDTO;
import org.acme.entity.Conta;
import org.acme.service.ContaService;

@Path("/conta")
public class ContaResource {

    ContaService contaService;

    public ContaResource(ContaService contaService) {
        this.contaService = contaService;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Conta criarConta(ContaRequestDTO contaRequestDTO) {
        Log.info("Criando conta: " + contaRequestDTO.email());
        return contaService.criarConta(contaRequestDTO);
    }
}

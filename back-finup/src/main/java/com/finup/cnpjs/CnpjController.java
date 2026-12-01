package com.finup.cnpjs;

import com.finup.cnpjs.dto.DetailCnpjResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cnpj")
@SecurityRequirement(name = "bearer-key")
public class CnpjController {

    @Autowired
    private CnpjService cnpjService;

    @GetMapping
    @Operation(summary = "Consulta um CNPJ via API do CNPJá",
               description = "Busca os dados do estabelecimento pelo CNPJ (com ou sem formatação). " +
                             "Verifica o cache local primeiro; se não encontrado, consulta a API do CNPJá e persiste o resultado.")
    public ResponseEntity<DetailCnpjResponse> buscarCnpj(@RequestParam String cnpj) {
        return cnpjService.buscarOuCriarCnpj(cnpj)
                .map(DetailCnpjResponse::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/cache")
    @Operation(summary = "Invalida o cache local de um CNPJ",
               description = "Remove o CNPJ do cache local, forçando nova consulta às APIs externas na próxima requisição GET.")
    public ResponseEntity<Void> invalidarCache(@RequestParam String cnpj) {
        cnpjService.invalidarCache(cnpj);
        return ResponseEntity.noContent().build();
    }
}

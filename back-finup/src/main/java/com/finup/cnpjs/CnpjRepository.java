package com.finup.cnpjs;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CnpjRepository extends JpaRepository<Cnpj, Long> {

    /**
     * Busca com JOIN FETCH para evitar LazyInitializationException
     * ao acessar classePrincipal e subClasse fora da transação.
     */
    @Query("SELECT c FROM Cnpj c LEFT JOIN FETCH c.classePrincipal LEFT JOIN FETCH c.subClasse WHERE c.cnpj = :cnpj")
    Optional<Cnpj> findByCnpjFetch(@Param("cnpj") String cnpj);

    Optional<Cnpj> findByCnpj(String cnpj);

    void deleteByCnpj(String cnpj);
}

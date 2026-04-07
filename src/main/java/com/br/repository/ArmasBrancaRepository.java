package com.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.br.ArmasBranca;

@Repository
public interface ArmasBrancaRepository extends JpaRepository<ArmasBranca, Long> {
    // Verifique se o "extends JpaRepository" está escrito corretamente
}
package com.saas.tarefaapiclient.repository;

import com.saas.tarefaapiclient.entity.Contato;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ContatoRepository extends JpaRepository<Contato, Long> {
    List<Contato> findByNomeContainingIgnoreCase(String nome);
    Optional<Contato> findByEmail(String email);
}

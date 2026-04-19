package com.saas.tarefaapiclient.service;

import com.saas.tarefaapiclient.entity.Contato;
import com.saas.tarefaapiclient.exception.RecursoNaoEncontradoException;
import com.saas.tarefaapiclient.repository.ContatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContatoService {

    @Autowired
    private ContatoRepository repository;

    public List<Contato> listarTodos() {
        return repository.findAll();
    }

    public Contato buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Contato não encontrado"));
    }

    public List<Contato> pesquisarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    public Contato criar(Contato contato) {
        repository.findByEmail(contato.getEmail())
                .ifPresent(c -> {
                    throw new RuntimeException("Email já cadastrado");
                });

        return repository.save(contato);
    }

    public Contato atualizar(Long id, Contato contatoAtualizado) {
        Contato contato = buscarPorId(id);

        contato.setNome(contatoAtualizado.getNome());
        contato.setEmail(contatoAtualizado.getEmail());
        contato.setTelefone(contatoAtualizado.getTelefone());

        return repository.save(contato);
    }

    public void deletar(Long id) {
        Contato contato = buscarPorId(id);
        repository.delete(contato);
    }
}
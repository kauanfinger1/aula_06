package com.saas.tarefaapiclient.controller;
import com.saas.tarefaapiclient.entity.Contato;
import com.saas.tarefaapiclient.service.ContatoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contatos")
public class ContatoController {

    @Autowired
    private ContatoService service;

    @GetMapping
    public List<Contato> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Contato buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/pesquisa")
    public List<Contato> pesquisar(@RequestParam String nome) {
        return service.pesquisarPorNome(nome);
    }

    @PostMapping
    public ResponseEntity<Contato> criar(@Valid @RequestBody Contato contato) {
        return ResponseEntity.status(201).body(service.criar(contato));
    }

    @PutMapping("/{id}")
    public Contato atualizar(@PathVariable Long id, @RequestBody Contato contato) {
        return service.atualizar(id, contato);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

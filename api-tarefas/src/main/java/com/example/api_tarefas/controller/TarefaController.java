package com.example.api_tarefas.controller;

import com.example.api_tarefas.model.Tarefa;
import com.example.api_tarefas.repository.TarefaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tarefas")
@CrossOrigin(origins = "*")
public class TarefaController {

    @Autowired
    private TarefaRepository tarefaRepository;

    @PostMapping
    public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) {
        try {
            Tarefa tarefaSalva = tarefaRepository.save(tarefa);
            return new ResponseEntity<>(tarefaSalva, HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<List<Tarefa>> listarTodasTarefas() {
        try {
            List<Tarefa> tarefas = tarefaRepository.findAll();

            if (tarefas.isEmpty()) {
                return new ResponseEntity<>(tarefas, HttpStatus.OK);
            }
            return new ResponseEntity<>(tarefas, HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarTarefaPorId(@PathVariable Long id) {
        try {
            Optional<Tarefa> tarefaOptional = tarefaRepository.findById(id);
            if (tarefaOptional.isPresent()) {
                return new ResponseEntity<>(tarefaOptional.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        try {
            Optional<Tarefa> tarefaOptional = tarefaRepository.findById(id);

            if (tarefaOptional.isPresent()) {

                Tarefa tarefaExistente = tarefaOptional.get();

                tarefaExistente.setNome(tarefaAtualizada.getNome());
                tarefaExistente.setDataEntrega(tarefaAtualizada.getDataEntrega());
                tarefaExistente.setResponsavel(tarefaAtualizada.getResponsavel());

                Tarefa tarefaSalva = tarefaRepository.save(tarefaExistente);

                return new ResponseEntity<>(tarefaSalva, HttpStatus.OK);

            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deletarTarefa(@PathVariable Long id) {
        try {
            Optional<Tarefa> tarefaOptional = tarefaRepository.findById(id);

            if (tarefaOptional.isPresent()) {
                tarefaRepository.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);

            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
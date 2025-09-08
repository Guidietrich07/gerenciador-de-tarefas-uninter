package br.com.guilhermedietrich.organizador_tarefas.controller;

import br.com.guilhermedietrich.organizador_tarefas.model.Tarefa;
import br.com.guilhermedietrich.organizador_tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefas" )
public class TarefaController {

    @Autowired
    private TarefaRepository tarefaRepository;

    //Criar uma nova tarefa (Post)
    @PostMapping
    public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) {
        tarefa.setNome(tarefa.getNome() + " - [Guilherme Dietrich 4698970]");
        Tarefa novaTarefa = tarefaRepository.save(tarefa);
        return new ResponseEntity<>(novaTarefa, HttpStatus.CREATED);
    }

    //Consultar todas as tarefas (GET)
    @GetMapping
    public List<Tarefa> listarTodasTarefas() {
        return tarefaRepository.findAll();
    }

    //Consultar uma tarefa específica pelo ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarTarefaPorId(@PathVariable Long id) {
        Optional<Tarefa> tarefa = tarefaRepository.findById(id);
        if (tarefa.isPresent()) {
            return new ResponseEntity<>(tarefa.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    //Atualizar uma tarefa existente (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        return tarefaRepository.findById(id)
                    .map(tarefa ->{
                        tarefa.setNome(tarefaAtualizada.getNome() + "- [Guilherme Dietrich 4698970]");
                        tarefa.setDataEntrega(tarefaAtualizada.getDataEntrega());
                        tarefa.setResponsavel(tarefaAtualizada.getResponsavel());
                        Tarefa tarefaSalva = tarefaRepository.save(tarefa);
                        return new ResponseEntity<>(tarefaSalva, HttpStatus.OK);
                    })
                    .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    //Remover uma tarefa (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerTarefa(@PathVariable Long id) {
        if (tarefaRepository.existsById(id)) {
            Optional<Tarefa> tarefaParaRemover = tarefaRepository.findById(id);
            System.out.println("Removendo tarefa: " + tarefaParaRemover.get().getNome());

            tarefaRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}

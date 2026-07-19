package br.com.tarefas;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tarefas")

public class TarefasController {

    @GetMapping
    public Tarefa recuperarTarefa() {
        Tarefa tarefa = new Tarefa();
        return tarefa;
    }
}

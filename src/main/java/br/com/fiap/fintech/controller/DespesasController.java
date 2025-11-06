package br.com.fiap.fintech.controller;

import br.com.fiap.fintech.model.Despesas;
import br.com.fiap.fintech.service.DespesasService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/despesa")
public class DespesasController {

    @Autowired
    private DespesasService despesaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Despesas salvar(@Valid @RequestBody Despesas despesas) {
        return despesaService.salvar(despesas);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Despesas buscarPorId(@PathVariable Long id) {
        return despesaService.buscarPorId(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Despesas> buscarTodos() {
        return despesaService.buscarTodos();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Despesas atualizar(@PathVariable Long id, @Valid @RequestBody Despesas despesas) {
        return despesaService.atualizar(id, despesas);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        despesaService.excluir(id);
    }
}

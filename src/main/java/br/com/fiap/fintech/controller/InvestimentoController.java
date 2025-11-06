package br.com.fiap.fintech.controller;

import br.com.fiap.fintech.model.Investimento;
import br.com.fiap.fintech.service.InvestimentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/investimento")
public class InvestimentoController {

    @Autowired
    private InvestimentoService investimentoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Investimento salvar(@Valid @RequestBody Investimento investimento) {
        return investimentoService.salvar(investimento);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Investimento buscarPorId(@PathVariable Long id) {
        return investimentoService.buscarPorId(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Investimento> buscarTodos() {
        return investimentoService.buscarTodos();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Investimento atualizar(@PathVariable Long id, @Valid @RequestBody Investimento investimento) {
        return investimentoService.atualizar(id, investimento);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        investimentoService.excluir(id);
    }
}

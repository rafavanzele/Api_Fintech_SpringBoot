package br.com.fiap.fintech.service;

import br.com.fiap.fintech.model.Despesas;
import br.com.fiap.fintech.repository.DespesasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class DespesasService {

    @Autowired
    private DespesasRepository despesasRepository;

    public Despesas salvar(Despesas despesas){

        return despesasRepository.save(despesas);
    }

    public Despesas buscarPorId(Long id) {
        return despesasRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Despesa não encontrada: " + id));
    }

    public List<Despesas> buscarTodos(){
        return despesasRepository.findAll();
    }

    public void excluir(Long id){
        try {
            despesasRepository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Despesa não encontrada: " + id);
        }
    }

    public Despesas atualizar(Long id, Despesas despesas){
        Despesas existente = despesasRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Despesa não encontrada: " + id));

        existente.setDescricao(despesas.getDescricao());
        existente.setValor(despesas.getValor());
        existente.setDataDespesa(despesas.getDataDespesa());
        existente.setIdUsuario(despesas.getIdUsuario());

        return despesasRepository.save(existente);
    }
}

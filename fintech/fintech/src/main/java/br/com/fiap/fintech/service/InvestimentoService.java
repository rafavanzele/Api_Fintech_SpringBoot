package br.com.fiap.fintech.service;

import br.com.fiap.fintech.model.Investimento;
import br.com.fiap.fintech.repository.InvestimentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class InvestimentoService {

    @Autowired
    private InvestimentoRepository investimentoRepository;

    public Investimento salvar(Investimento investimento) {
        return investimentoRepository.save(investimento);
    }

    public Investimento buscarPorId(Long id) {
        return investimentoRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Investimento não encontrado: " + id));
    }

    public List<Investimento> buscarTodos() {
        return investimentoRepository.findAll();
    }

    public void excluir(Long id) {
        try {
            investimentoRepository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Investimento não encontrado: " + id);
        }
    }

    public Investimento atualizar(Long id, Investimento investimento) {
        Investimento existente = investimentoRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Investimento não encontrado: " + id));

        existente.setIdUsuario(investimento.getIdUsuario());
        existente.setTipoInvestimento(investimento.getTipoInvestimento());
        existente.setDataInvestimento(investimento.getDataInvestimento());
        existente.setValor(investimento.getValor());
        existente.setDescricao(investimento.getDescricao());

        return investimentoRepository.save(existente);
    }
}


package br.ulbra.controller;

import br.ulbra.model.Chamado;
import br.ulbra.service.ChamadoService;
import java.util.List;

public class ChamadoController {

    private ChamadoService service = new ChamadoService();

    public String salvar(Chamado chamado) {
        try {
            service.salvar(chamado);
            return "Chamado salvo com sucesso!";
        } catch (Exception e) {
            return "Erro ao salvar: " + e.getMessage();
        }
    }

    public List<Chamado> listar() {
        try {
            return service.listar();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar chamados: " + e.getMessage());
        }
    }

    public Chamado buscarPorId(Long id) {
        try {
            return service.buscarPorId(id);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar chamado: " + e.getMessage());
        }
    }

    public String atualizar(Chamado chamado) {
        try {
            service.atualizar(chamado);
            return "Chamado atualizado com sucesso!";
        } catch (Exception e) {
            return "Erro ao atualizar: " + e.getMessage();
        }
    }

    public String excluir(Long id) {
        try {
            service.excluir(id);
            return "Chamado excluído com sucesso!";
        } catch (Exception e) {
            return "Erro ao excluir: " + e.getMessage();
        }
    }
}
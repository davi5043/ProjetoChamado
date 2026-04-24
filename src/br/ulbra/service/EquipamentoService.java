package br.ulbra.service;

import br.ulbra.dao.EquipamentoDAO;
import br.ulbra.dao.EquipamentoDAOImpl;
import br.ulbra.model.Equipamento;
import java.util.List;

public class EquipamentoService {

    private EquipamentoDAO dao;

    public EquipamentoService() {
        this.dao = new EquipamentoDAOImpl();
    }

    public void salvar(Equipamento e) {
        validar(e);
        dao.salvar(e);
    }

    public void editar(Equipamento e) {
        if (e.getId_equipamento() == 0) {
            throw new RuntimeException("ID inválido!");
        }
        validar(e);
        dao.editar(e);
    }

    public void excluir(int id) {
        dao.excluir(id);
    }

    public List<Equipamento> listar() {
        return dao.listar();
    }

    private void validar(Equipamento e) {
        if (e.getTag_patrimonio() == null || e.getTag_patrimonio().isEmpty()) {
            throw new RuntimeException("Tag obrigatória!");
        }
        if (e.getTipo() == null || e.getTipo().isEmpty()) {
            throw new RuntimeException("Tipo obrigatório!");
        }
        if (e.getSala() == null || e.getSala().isEmpty()) {
            throw new RuntimeException("Sala obrigatória!");
        }
    }
}
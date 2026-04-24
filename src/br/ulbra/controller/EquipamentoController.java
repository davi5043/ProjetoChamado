package br.ulbra.controller;

import br.ulbra.model.Equipamento;
import br.ulbra.service.EquipamentoService;
import java.util.List;

public class EquipamentoController {

    private EquipamentoService service = new EquipamentoService();

    public void salvar(String tag, String tipo, String sala) {
        Equipamento e = new Equipamento();
        e.setTag_patrimonio(tag);
        e.setTipo(tipo);
        e.setSala(sala);

        service.salvar(e);
    }

    public void editar(int id, String tag, String tipo, String sala) {
        Equipamento e = new Equipamento();
        e.setId_equipamento(id);
        e.setTag_patrimonio(tag);
        e.setTipo(tipo);
        e.setSala(sala);

        service.editar(e);
    }

    public void excluir(int id) {
        service.excluir(id);
    }

    public List<Equipamento> listar() {
        return service.listar();
    }
}
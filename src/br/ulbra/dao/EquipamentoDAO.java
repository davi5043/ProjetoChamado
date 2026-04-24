package br.ulbra.dao;

import br.ulbra.model.Equipamento;
import java.util.List;

public interface EquipamentoDAO {
    void salvar(Equipamento e);
    void editar(Equipamento e);
    void excluir(int id);
    List<Equipamento> listar();
}
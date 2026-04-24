package br.ulbra.service;

import br.ulbra.dao.ChamadoDAO;
import br.ulbra.dao.ChamadoDAOImpl;
import br.ulbra.model.Chamado;
import java.util.List;

public class ChamadoService {

    private ChamadoDAO dao = new ChamadoDAOImpl();

    public void salvar(Chamado chamado) {
        if (chamado == null) {
            throw new RuntimeException("Chamado não pode ser nulo!");
        }
        if (chamado.getProblemaRelatado() == null || chamado.getProblemaRelatado().trim().isEmpty()) {
            throw new RuntimeException("O campo Problema é obrigatório!");
        }
        if (chamado.getStatus() == null || chamado.getStatus().trim().isEmpty()) {
            chamado.setStatus("PENDENTE");
        }
        if (chamado.getPrioridade() == null || chamado.getPrioridade().trim().isEmpty()) {
            chamado.setPrioridade("MÉDIA");
        }
        if (chamado.getDataAbertura() == null) {
            chamado.setDataAbertura(new java.sql.Date(System.currentTimeMillis()));
        }
        dao.salvar(chamado);
    }

    public List<Chamado> listar() {
        return dao.listar();
    }

    public Chamado buscarPorId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido para busca!");
        }
        Chamado chamado = dao.buscarPorId(id);
        if (chamado == null) {
            throw new RuntimeException("Chamado não encontrado!");
        }
        return chamado;
    }

    public void atualizar(Chamado chamado) {
        if (chamado == null) {
            throw new RuntimeException("Chamado não pode ser nulo!");
        }
        if (chamado.getId() <= 0) {
            throw new RuntimeException("ID inválido para atualização!");
        }
        dao.atualizar(chamado);
    }

    public void excluir(Long id) {
        if (id == null || id <= 0) {
            throw new RuntimeException("ID inválido para exclusão!");
        }
        dao.excluir(id);
    }
}
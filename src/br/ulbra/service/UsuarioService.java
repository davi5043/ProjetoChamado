package br.ulbra.service;

import br.ulbra.dao.UsuarioDAO;
import br.ulbra.dao.UsuarioDAOImpl;
import br.ulbra.model.Usuario;
import java.util.List;

public class UsuarioService {

    private UsuarioDAO dao;

    public UsuarioService() {
        this.dao = new UsuarioDAOImpl();
    }

    public UsuarioService(UsuarioDAO dao) {
        this.dao = dao;
    }

    public void salvar(Usuario usuario) {
        validar(usuario);
        dao.salvar(usuario);
    }

    public void atualizar(Usuario usuario) {
        if (usuario.getId_usuario() == 0) {
            throw new RuntimeException("ID inválido!");
        }
        validar(usuario);
        dao.atualizar(usuario);
    }

    public void excluir(long id) {
        dao.deletar((int) id);  
    }

    public List<Usuario> listar() {
        return dao.listar();
    }

    private void validar(Usuario usuario) {
        if (usuario.getNome() == null || usuario.getNome().isEmpty()) {
            throw new RuntimeException("Nome é obrigatório!");
        }
        if (usuario.getEmail() == null || usuario.getEmail().isEmpty()) {
            throw new RuntimeException("Email é obrigatório!");
        }
        if (usuario.getSenha() == null || usuario.getSenha().isEmpty()) {
            throw new RuntimeException("Senha é obrigatória!");
        }
    }
}
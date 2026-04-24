package br.ulbra.controller;

import br.ulbra.model.Usuario;
import br.ulbra.service.UsuarioService;
import java.util.List;

public class UsuarioController {

    private UsuarioService service;

    public UsuarioController() {
        this.service = new UsuarioService();
    }

    public void salvar(String nome,String cargo, String email, String senha ) {
        Usuario u = new Usuario();
        u.setNome(nome);
        u.setCargo(cargo);
        u.setEmail(email);
        u.setSenha(senha);
        service.salvar(u);
    }

    public void editar(long id, String nome, String cargo,String email, String senha ) {
        Usuario u = new Usuario();
        u.setId_usuario((int) id);
        u.setNome(nome);
        u.setCargo(cargo);
        u.setEmail(email);
        u.setSenha(senha);
        service.atualizar(u);
    }

    public void excluir(long id) {
        service.excluir(id);
    }

    public List<Usuario> listar() {
        return service.listar();
    }
}
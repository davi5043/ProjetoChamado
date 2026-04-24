package br.ulbra.dao;

import br.ulbra.model.Usuario;
import java.util.List;

public interface UsuarioDAO {
    void salvar(Usuario usuario);
    List<Usuario> listar();
    Usuario buscarPorId(int id);   
    void atualizar(Usuario usuario);
    void deletar(int id);
    Usuario logar(String email, String senhaDigitada);
}
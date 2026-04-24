package br.ulbra.dao;

import br.ulbra.model.Equipamento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EquipamentoDAOImpl implements EquipamentoDAO {

    @Override
    public void salvar(Equipamento e) {
        String sql = "INSERT INTO equipamentos (tag_patrimonio, tipo, sala) VALUES (?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, e.getTag_patrimonio());
            stmt.setString(2, e.getTipo());
            stmt.setString(3, e.getSala());
            stmt.executeUpdate();
        } catch (Exception ex) {
            throw new RuntimeException("Erro ao salvar equipamento: " + ex.getMessage());
        }
    }

    @Override
    public void editar(Equipamento e) {
        String sql = "UPDATE equipamentos SET tag_patrimonio=?, tipo=?, sala=? WHERE id_equipamento=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, e.getTag_patrimonio());
            stmt.setString(2, e.getTipo());
            stmt.setString(3, e.getSala());
            stmt.setInt(4, e.getId_equipamento());
            stmt.executeUpdate();
        } catch (Exception ex) {
            throw new RuntimeException("Erro ao editar equipamento: " + ex.getMessage());
        }
    }

    @Override
public void excluir(int id) {
    String sqlChamados = "DELETE FROM chamado_tecnico WHERE id_equipamento = ?";
    String sqlEquip = "DELETE FROM equipamentos WHERE id_equipamento = ?";

    try (Connection conn = ConnectionFactory.getConnection()) {
        PreparedStatement stmt1 = conn.prepareStatement(sqlChamados);
        stmt1.setInt(1, id);
        stmt1.executeUpdate();

        PreparedStatement stmt2 = conn.prepareStatement(sqlEquip);
        stmt2.setInt(1, id);
        stmt2.executeUpdate();

    } catch (Exception ex) {
        throw new RuntimeException("Erro ao excluir equipamento: " + ex.getMessage());
    }
}

    @Override
    public List<Equipamento> listar() {
        String sql = "SELECT * FROM equipamentos ORDER BY id_equipamento";
        List<Equipamento> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Equipamento e = new Equipamento();
                e.setId_equipamento(rs.getInt("id_equipamento"));
                e.setTag_patrimonio(rs.getString("tag_patrimonio"));
                e.setTipo(rs.getString("tipo"));
                e.setSala(rs.getString("sala"));
                lista.add(e);
            }
        } catch (Exception ex) {
            throw new RuntimeException("Erro ao listar equipamentos: " + ex.getMessage());
        }
        return lista;
    }
}
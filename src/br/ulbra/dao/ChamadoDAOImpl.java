package br.ulbra.dao;

import br.ulbra.model.Chamado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChamadoDAOImpl implements ChamadoDAO {

    @Override
    public void salvar(Chamado c) {
        String sql = "INSERT INTO chamado_tecnico "
                + "(id_usuario, id_equipamento, problema_relatado, diagnostico_tecnico, prioridade, status, data_abertura) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, c.getIdUsuario());
            stmt.setLong(2, c.getIdEquipamento());
            stmt.setString(3, c.getProblemaRelatado());
            stmt.setString(4, c.getDiagnosticoTecnico());
            stmt.setString(5, c.getPrioridade());
            stmt.setString(6, c.getStatus());

            if (c.getDataAbertura() != null) {
                stmt.setTimestamp(7, new Timestamp(c.getDataAbertura().getTime()));
            } else {
                stmt.setTimestamp(7, null);
            }

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar: " + e.getMessage());
        }
    }

    @Override
public List<Chamado> listar() {
    List<Chamado> lista = new ArrayList<>();
    String sql = "SELECT ct.*, " +
                 "u.nome AS nome_usuario, " +
                 "e.tipo AS nome_equipamento, " +
                 "e.sala AS sala_equipamento " +
                 "FROM chamado_tecnico ct " +
                 "JOIN usuarios u ON ct.id_usuario = u.id_usuario " +
                 "JOIN equipamentos e ON ct.id_equipamento = e.id_equipamento";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

  while (rs.next()) {
    Chamado c = new Chamado();
    c.setId(rs.getLong("id"));
    c.setIdUsuario(rs.getLong("id_usuario"));
    c.setNomeUsuario(rs.getString("nome_usuario"));
    c.setIdEquipamento(rs.getLong("id_equipamento"));
    c.setNomeEquipamento(rs.getString("nome_equipamento"));
    c.setSala(rs.getString("sala_equipamento"));
    c.setProblemaRelatado(rs.getString("problema_relatado"));
    c.setDiagnosticoTecnico(rs.getString("diagnostico_tecnico"));
    c.setPrioridade(rs.getString("prioridade"));
    c.setStatus(rs.getString("status"));

    
    System.out.println("=== CHAMADO ID: " + c.getId());
    System.out.println("Nome usuario: " + c.getNomeUsuario());
    System.out.println("Nome equipamento: " + c.getNomeEquipamento());
    System.out.println("Sala: " + c.getSala());

    Timestamp ts = rs.getTimestamp("data_abertura");
    if (ts != null) {
        c.setDataAbertura(new java.sql.Date(ts.getTime()));
    }
    lista.add(c);
}

    } catch (SQLException e) {
        throw new RuntimeException("Erro ao listar chamados: " + e.getMessage());
    }

    return lista;
}

    @Override
    public Chamado buscarPorId(Long id) {
        String sql = "SELECT * FROM chamado_tecnico WHERE id = ?";
        Chamado c = null;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                c = new Chamado();
                c.setId(rs.getLong("id"));
                c.setIdUsuario(rs.getLong("id_usuario"));
                c.setIdEquipamento(rs.getLong("id_equipamento"));
                c.setProblemaRelatado(rs.getString("problema_relatado"));
                c.setDiagnosticoTecnico(rs.getString("diagnostico_tecnico"));
                c.setPrioridade(rs.getString("prioridade"));
                c.setStatus(rs.getString("status"));

                Timestamp ts = rs.getTimestamp("data_abertura");
                if (ts != null) {
                    c.setDataAbertura(new java.sql.Date(ts.getTime()));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar: " + e.getMessage());
        }

        return c;
    }

    @Override
    public void atualizar(Chamado c) {
        String sql = "UPDATE chamado_tecnico SET "
                + "id_usuario=?, id_equipamento=?, problema_relatado=?, "
                + "diagnostico_tecnico=?, prioridade=?, status=? WHERE id=?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, c.getIdUsuario());
            stmt.setLong(2, c.getIdEquipamento());
            stmt.setString(3, c.getProblemaRelatado());
            stmt.setString(4, c.getDiagnosticoTecnico());
            stmt.setString(5, c.getPrioridade());
            stmt.setString(6, c.getStatus());
            stmt.setLong(7, c.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar: " + e.getMessage());
        }
    }

    @Override
    public void excluir(Long id) {
        String sql = "DELETE FROM chamado_tecnico WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir: " + e.getMessage());
        }
    }
}

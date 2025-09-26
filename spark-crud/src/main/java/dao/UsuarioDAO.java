package dao;

import model.Usuario;
import service.Database;
import java.sql.*;
import java.util.*;

public class UsuarioDAO {
    public void create(Usuario u) throws SQLException {
        String sql = "INSERT INTO usuario(nome,email) VALUES(?,?)";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getNome());
            ps.setString(2, u.getEmail());
            ps.executeUpdate();
        }
    }

    public List<Usuario> listAll() throws SQLException {
        List<Usuario> list = new ArrayList<>();
        String sql = "SELECT * FROM usuario";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Usuario(
                  rs.getInt("id"),
                  rs.getString("nome"),
                  rs.getString("email")
                ));
            }
        }
        return list;
    }

    public void update(Usuario u) throws SQLException {
        String sql = "UPDATE usuario SET nome=?, email=? WHERE id=?";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getNome());
            ps.setString(2, u.getEmail());
            ps.setInt(3, u.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM usuario WHERE id=?";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}


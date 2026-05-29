package com.example.levelup.repository;

import com.example.levelup.database.ConexionDB;
import com.example.levelup.model.Categoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepositorioCategoriaDAO implements RepositorioDAO<Categoria, Integer> {

    @Override
    public boolean add(Categoria data) {
        String sql = "INSERT INTO categoria (nombre, descripcion) VALUES (?, ?)";

        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, data.getNombre());
            ps.setString(2, data.getDescripcion());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public boolean remove(Integer id) {
        String sql = "DELETE FROM categoria WHERE id_categoria = ?";

        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public Categoria findById(Integer id) {
        String sql = "SELECT * FROM categoria WHERE id_categoria = ?";

        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Categoria categoria = new Categoria();

                    categoria.setIdCategoria(rs.getInt("id_categoria"));
                    categoria.setNombre(rs.getString("nombre"));
                    categoria.setDescripcion(rs.getString("descripcion"));

                    return categoria;
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Categoria data) {
        String sql = "UPDATE categoria SET nombre = ?, descripcion = ? WHERE id_categoria = ?";

        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, data.getNombre());
            ps.setString(2, data.getDescripcion());
            ps.setInt(3, data.getIdCategoria());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public List<Categoria> getList() {
        String sql = "SELECT * FROM categoria";

        List<Categoria> categorias = new ArrayList<>();

        try (
                Statement statement = ConexionDB.getConexion().createStatement();
                ResultSet rs = statement.executeQuery(sql)
        ) {
            while (rs.next()) {
                Categoria categoria = new Categoria();

                categoria.setIdCategoria(rs.getInt("id_categoria"));
                categoria.setNombre(rs.getString("nombre"));
                categoria.setDescripcion(rs.getString("descripcion"));

                categorias.add(categoria);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return categorias;
    }
}
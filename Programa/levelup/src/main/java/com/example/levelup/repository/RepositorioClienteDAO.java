package com.example.levelup.repository;

import com.example.levelup.database.ConexionDB;
import com.example.levelup.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepositorioClienteDAO implements RepositorioDAO<Cliente, Integer> {

    @Override
    public boolean add(Cliente data) {
        String sql = """
                INSERT INTO cliente 
                (nombre, apellidos, email, telefono, direccion, fecha_registro)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, data.getNombre());
            ps.setString(2, data.getApellidos());
            ps.setString(3, data.getEmail());
            ps.setString(4, data.getTelefono());
            ps.setString(5, data.getDireccion());
            ps.setDate(6, Date.valueOf(data.getFechaRegistro()));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public boolean remove(Integer id) {
        String sql = "DELETE FROM cliente WHERE id_cliente = ?";

        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public Cliente findById(Integer id) {
        String sql = "SELECT * FROM cliente WHERE id_cliente = ?";

        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return crearClienteDesdeResultSet(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Cliente data) {
        String sql = """
                UPDATE cliente 
                SET nombre = ?, apellidos = ?, email = ?, telefono = ?, direccion = ?, fecha_registro = ?
                WHERE id_cliente = ?
                """;

        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, data.getNombre());
            ps.setString(2, data.getApellidos());
            ps.setString(3, data.getEmail());
            ps.setString(4, data.getTelefono());
            ps.setString(5, data.getDireccion());
            ps.setDate(6, Date.valueOf(data.getFechaRegistro()));
            ps.setInt(7, data.getIdCliente());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public List<Cliente> getList() {
        String sql = "SELECT * FROM cliente";

        List<Cliente> clientes = new ArrayList<>();

        try (
                Statement statement = ConexionDB.getConexion().createStatement();
                ResultSet rs = statement.executeQuery(sql)
        ) {
            while (rs.next()) {
                clientes.add(crearClienteDesdeResultSet(rs));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return clientes;
    }

    private Cliente crearClienteDesdeResultSet(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente();

        cliente.setIdCliente(rs.getInt("id_cliente"));
        cliente.setNombre(rs.getString("nombre"));
        cliente.setApellidos(rs.getString("apellidos"));
        cliente.setEmail(rs.getString("email"));
        cliente.setTelefono(rs.getString("telefono"));
        cliente.setDireccion(rs.getString("direccion"));
        cliente.setFechaRegistro(rs.getDate("fecha_registro").toLocalDate());

        return cliente;
    }
}
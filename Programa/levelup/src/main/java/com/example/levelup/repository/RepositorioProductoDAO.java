package com.example.levelup.repository;

import com.example.levelup.database.ConexionDB;
import com.example.levelup.model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepositorioProductoDAO implements RepositorioDAO<Producto, Integer> {

    @Override
    public boolean add(Producto data) {
        String sql = """
                INSERT INTO producto 
                (nombre, descripcion, precio, stock, tipo_producto, talla, compania, id_categoria, id_proveedor)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, data.getNombre());
            ps.setString(2, data.getDescripcion());
            ps.setDouble(3, data.getPrecio());
            ps.setInt(4, data.getStock());
            ps.setString(5, data.getTipoProducto());
            ps.setString(6, data.getTalla());
            ps.setString(7, data.getCompania());
            ps.setInt(8, data.getIdCategoria());
            ps.setInt(9, data.getIdProveedor());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public boolean remove(Integer id) {
        String sql = "DELETE FROM producto WHERE id_producto = ?";

        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public Producto findById(Integer id) {
        String sql = "SELECT * FROM producto WHERE id_producto = ?";

        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return crearProductoDesdeResultSet(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Producto data) {
        String sql = """
                UPDATE producto 
                SET nombre = ?, descripcion = ?, precio = ?, stock = ?, tipo_producto = ?, 
                    talla = ?, compania = ?, id_categoria = ?, id_proveedor = ?
                WHERE id_producto = ?
                """;

        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, data.getNombre());
            ps.setString(2, data.getDescripcion());
            ps.setDouble(3, data.getPrecio());
            ps.setInt(4, data.getStock());
            ps.setString(5, data.getTipoProducto());
            ps.setString(6, data.getTalla());
            ps.setString(7, data.getCompania());
            ps.setInt(8, data.getIdCategoria());
            ps.setInt(9, data.getIdProveedor());
            ps.setInt(10, data.getIdProducto());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public List<Producto> getList() {
        String sql = "SELECT * FROM producto";

        List<Producto> productos = new ArrayList<>();

        try (
                Statement statement = ConexionDB.getConexion().createStatement();
                ResultSet rs = statement.executeQuery(sql)
        ) {
            while (rs.next()) {
                productos.add(crearProductoDesdeResultSet(rs));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return productos;
    }

    private Producto crearProductoDesdeResultSet(ResultSet rs) throws SQLException {
        Producto producto = new Producto();

        producto.setIdProducto(rs.getInt("id_producto"));
        producto.setNombre(rs.getString("nombre"));
        producto.setDescripcion(rs.getString("descripcion"));
        producto.setPrecio(rs.getDouble("precio"));
        producto.setStock(rs.getInt("stock"));
        producto.setTipoProducto(rs.getString("tipo_producto"));
        producto.setTalla(rs.getString("talla"));
        producto.setCompania(rs.getString("compania"));
        producto.setIdCategoria(rs.getInt("id_categoria"));
        producto.setIdProveedor(rs.getInt("id_proveedor"));

        return producto;
    }

    public int newIdProduct() {
        String sql = "SELECT IFNULL(MAX(id_producto), 0) + 1 AS nuevo_id FROM producto";

        try (
                Statement st = ConexionDB.getConexion().createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {
            if (rs.next()) {
                return rs.getInt("nuevo_id");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return 1;
    }
}

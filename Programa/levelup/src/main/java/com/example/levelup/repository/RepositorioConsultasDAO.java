package com.example.levelup.repository;

import com.example.levelup.database.ConexionDB;
import com.example.levelup.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepositorioConsultasDAO {

    public List<ResumenFacturacionCliente> getFacturacionPorCliente() {
        String sql = """
                SELECT CONCAT(c.nombre, ' ', c.apellidos) AS nombre_cliente,
                       SUM(p.total) AS total_facturado
                FROM cliente c
                INNER JOIN pedido p ON c.id_cliente = p.id_cliente
                GROUP BY c.id_cliente, c.nombre, c.apellidos
                ORDER BY total_facturado DESC
                """;

        List<ResumenFacturacionCliente> lista = new ArrayList<>();

        try (
                Statement st = ConexionDB.getConexion().createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {
            while (rs.next()) {
                lista.add(new ResumenFacturacionCliente(
                        rs.getString("nombre_cliente"),
                        rs.getDouble("total_facturado")
                ));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public List<ResumenFacturacionCategoria> getFacturacionPorCategoria() {
        String sql = """
                SELECT c.nombre AS nombre_categoria,
                       SUM(dp.subtotal) AS total_facturado
                FROM categoria c
                INNER JOIN producto p ON c.id_categoria = p.id_categoria
                INNER JOIN detalle_pedido dp ON p.id_producto = dp.id_producto
                GROUP BY c.id_categoria, c.nombre
                ORDER BY total_facturado DESC
                """;

        List<ResumenFacturacionCategoria> lista = new ArrayList<>();

        try (
                Statement st = ConexionDB.getConexion().createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {
            while (rs.next()) {
                lista.add(new ResumenFacturacionCategoria(
                        rs.getString("nombre_categoria"),
                        rs.getDouble("total_facturado")
                ));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public List<ProductoMasVendido> getProductosMasVendidos() {
        String sql = """
                SELECT p.nombre AS nombre_producto,
                       SUM(dp.cantidad) AS cantidad_vendida,
                       SUM(dp.subtotal) AS total_facturado
                FROM producto p
                INNER JOIN detalle_pedido dp ON p.id_producto = dp.id_producto
                GROUP BY p.id_producto, p.nombre
                ORDER BY cantidad_vendida DESC
                LIMIT 10
                """;

        List<ProductoMasVendido> lista = new ArrayList<>();

        try (
                Statement st = ConexionDB.getConexion().createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {
            while (rs.next()) {
                lista.add(new ProductoMasVendido(
                        rs.getString("nombre_producto"),
                        rs.getInt("cantidad_vendida"),
                        rs.getDouble("total_facturado")
                ));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public List<Producto> getProductosBajoStock() {
        String sql = """
                SELECT *
                FROM producto
                WHERE stock <= 5
                ORDER BY stock ASC
                """;

        List<Producto> lista = new ArrayList<>();

        try (
                Statement st = ConexionDB.getConexion().createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {
            while (rs.next()) {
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

                lista.add(producto);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public List<ResumenProductoCategoria> getResumenProductosPorCategoria() {
        String sql = """
            SELECT p.nombre,
                   p.tipo_producto,
                   p.precio,
                   p.stock,
                   p.compania,
                   c.nombre AS categoria,
                   IFNULL((
                       SELECT SUM(dp.subtotal)
                       FROM detalle_pedido dp
                       INNER JOIN producto p2 ON dp.id_producto = p2.id_producto
                       WHERE p2.id_categoria = c.id_categoria
                   ), 0) AS total_recaudado_categoria
            FROM producto p
            INNER JOIN categoria c ON p.id_categoria = c.id_categoria
            ORDER BY c.nombre, p.nombre
            """;

        List<ResumenProductoCategoria> lista = new ArrayList<>();

        try (
                Statement st = ConexionDB.getConexion().createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {
            while (rs.next()) {
                lista.add(new ResumenProductoCategoria(
                        rs.getString("nombre"),
                        rs.getString("tipo_producto"),
                        rs.getDouble("precio"),
                        rs.getInt("stock"),
                        rs.getString("compania"),
                        rs.getString("categoria"),
                        rs.getDouble("total_recaudado_categoria")
                ));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }
}

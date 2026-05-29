package com.example.levelup;

import com.example.levelup.model.*;
import com.example.levelup.repository.*;
import com.example.levelup.service.LlmService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.util.List;

public class LevelUpController {

    @FXML private VBox panelCatalogo;
    @FXML private VBox panelEdicion;
    @FXML private VBox panelIA;
    @FXML private VBox panelResumenCategoria;
    @FXML private VBox panelListadoClientes;
    @FXML private VBox panelResumenFacturacion;
    @FXML private VBox panelFacturacionCategoria;
    @FXML private VBox panelProductosMasVendidos;
    @FXML private VBox panelProductosBajoStock;

    @FXML private TableView<Producto> tablaCatalogo;
    @FXML private TableColumn<Producto, Integer> colIdProductoCatalogo;
    @FXML private TableColumn<Producto, String> colNombreProductoCatalogo;
    @FXML private TableColumn<Producto, String> colTipoProductoCatalogo;
    @FXML private TableColumn<Producto, Double> colPrecioProductoCatalogo;
    @FXML private TableColumn<Producto, Integer> colStockProductoCatalogo;
    @FXML private TableColumn<Producto, String> colCompaniaProductoCatalogo;

    @FXML private TableView<Cliente> tablaClientes;
    @FXML private TableColumn<Cliente, Integer> colIdCliente;
    @FXML private TableColumn<Cliente, String> colNombreCliente;
    @FXML private TableColumn<Cliente, String> colApellidosCliente;
    @FXML private TableColumn<Cliente, String> colEmailCliente;
    @FXML private TableColumn<Cliente, String> colTelefonoCliente;
    @FXML private TableColumn<Cliente, String> colFechaRegistroCliente;

    @FXML private TableView<ResumenFacturacionCliente> tablaFacturacionCliente;
    @FXML private TableColumn<ResumenFacturacionCliente, String> colNombreClienteFacturacion;
    @FXML private TableColumn<ResumenFacturacionCliente, Double> colTotalClienteFacturacion;

    @FXML private TableView<ResumenFacturacionCategoria> tablaFacturacionCategoria;
    @FXML private TableColumn<ResumenFacturacionCategoria, String> colNombreCategoriaFacturacion;
    @FXML private TableColumn<ResumenFacturacionCategoria, Double> colTotalCategoriaFacturacion;

    @FXML private TableView<ProductoMasVendido> tablaProductosMasVendidos;
    @FXML private TableColumn<ProductoMasVendido, String> colNombreProductoVendido;
    @FXML private TableColumn<ProductoMasVendido, Integer> colCantidadVendida;
    @FXML private TableColumn<ProductoMasVendido, Double> colTotalProductoVendido;

    @FXML private TableView<Producto> tablaProductosBajoStock;
    @FXML private TableColumn<Producto, String> colNombreProductoStock;
    @FXML private TableColumn<Producto, String> colTipoProductoStock;
    @FXML private TableColumn<Producto, Integer> colStockProducto;

    @FXML private TableView<ResumenProductoCategoria> tablaResumenProductoCategoria;
    @FXML private TableColumn<ResumenProductoCategoria, String> colNombreResumenCategoria;
    @FXML private TableColumn<ResumenProductoCategoria, String> colTipoResumenCategoria;
    @FXML private TableColumn<ResumenProductoCategoria, Double> colPrecioResumenCategoria;
    @FXML private TableColumn<ResumenProductoCategoria, Integer> colStockResumenCategoria;
    @FXML private TableColumn<ResumenProductoCategoria, String> colCompaniaResumenCategoria;
    @FXML private TableColumn<ResumenProductoCategoria, String> colCategoriaResumenCategoria;
    @FXML private TableColumn<ResumenProductoCategoria, Double> colTotalResumenCategoria;

    @FXML private TextField txtIdProducto;
    @FXML private TextField txtNombreProducto;
    @FXML private TextField txtDescripcionProducto;
    @FXML private TextField txtPrecioProducto;
    @FXML private TextField txtStockProducto;
    @FXML private TextField txtTipoProducto;
    @FXML private TextField txtTallaProducto;
    @FXML private TextField txtCompaniaProducto;
    @FXML private TextField txtIdProveedorProducto;
    @FXML private TextField txtTipoIA;
    @FXML private TextField txtFranquiciaProducto;

    @FXML private ComboBox<Categoria> comboCategoriaProducto;
    @FXML private Label lblMensajeProducto;

    private final RepositorioClienteDAO repositorioClienteDAO = new RepositorioClienteDAO();
    private final RepositorioProductoDAO repositorioProductoDAO = new RepositorioProductoDAO();
    private final RepositorioCategoriaDAO repositorioCategoriaDAO = new RepositorioCategoriaDAO();
    private final RepositorioConsultasDAO repositorioConsultasDAO = new RepositorioConsultasDAO();
    private final LlmService llmService = new LlmService();

    private List<Producto> productos;
    private List<Categoria> categorias;
    private int posicionProductoActual;

    @FXML
    public void initialize() {
        configurarTablaCatalogo();
        configurarTablaClientes();
        configurarTablasConsultas();

        cargarCategoriasFormulario();
        cargarProductosFormulario();
        cargarCatalogo();
        cargarClientes();
    }

    public void mostrarCatalogo(ActionEvent actionEvent) {
        ocultarPaneles();
        cargarCatalogo();
        panelCatalogo.setVisible(true);
    }

    public void mostrarEdicion(ActionEvent actionEvent) {
        ocultarPaneles();
        cargarCategoriasFormulario();
        cargarProductosFormulario();
        panelEdicion.setVisible(true);
    }

    public void mostrarResumenCategoria(ActionEvent actionEvent) {
        ocultarPaneles();
        cargarResumenInventarioCategoria();
        panelResumenCategoria.setVisible(true);
    }

    public void mostrarListadoClientes(ActionEvent actionEvent) {
        ocultarPaneles();
        cargarClientes();
        panelListadoClientes.setVisible(true);
    }

    public void mostrarResumenFacturacion(ActionEvent actionEvent) {
        ocultarPaneles();
        cargarFacturacionCliente();
        panelResumenFacturacion.setVisible(true);
    }

    public void mostrarFacturacionCategoria(ActionEvent actionEvent) {
        ocultarPaneles();
        tablaFacturacionCategoria.setItems(FXCollections.observableArrayList(
                repositorioConsultasDAO.getFacturacionPorCategoria()
        ));
        panelFacturacionCategoria.setVisible(true);
    }

    public void mostrarProductosMasVendidos(ActionEvent actionEvent) {
        ocultarPaneles();
        tablaProductosMasVendidos.setItems(FXCollections.observableArrayList(
                repositorioConsultasDAO.getProductosMasVendidos()
        ));
        panelProductosMasVendidos.setVisible(true);
    }

    public void mostrarProductosBajoStock(ActionEvent actionEvent) {
        ocultarPaneles();
        tablaProductosBajoStock.setItems(FXCollections.observableArrayList(
                repositorioConsultasDAO.getProductosBajoStock()
        ));
        panelProductosBajoStock.setVisible(true);
    }

    public void abrirPanelIA(ActionEvent actionEvent) {
        txtTipoIA.setText(txtTipoProducto.getText());
        panelIA.setVisible(true);
    }

    public void cerrarPanelIA(ActionEvent actionEvent) {
        panelIA.setVisible(false);
    }

    private void ocultarPaneles() {
        panelCatalogo.setVisible(false);
        panelEdicion.setVisible(false);
        panelIA.setVisible(false);
        panelResumenCategoria.setVisible(false);
        panelListadoClientes.setVisible(false);
        panelResumenFacturacion.setVisible(false);
        panelFacturacionCategoria.setVisible(false);
        panelProductosMasVendidos.setVisible(false);
        panelProductosBajoStock.setVisible(false);
    }

    private void configurarTablaCatalogo() {
        colIdProductoCatalogo.setCellValueFactory(new PropertyValueFactory<>("idProducto"));
        colNombreProductoCatalogo.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTipoProductoCatalogo.setCellValueFactory(new PropertyValueFactory<>("tipoProducto"));
        colPrecioProductoCatalogo.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStockProductoCatalogo.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colCompaniaProductoCatalogo.setCellValueFactory(new PropertyValueFactory<>("compania"));
    }

    private void configurarTablaClientes() {
        colIdCliente.setCellValueFactory(new PropertyValueFactory<>("idCliente"));
        colNombreCliente.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellidosCliente.setCellValueFactory(new PropertyValueFactory<>("apellidos"));
        colEmailCliente.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTelefonoCliente.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colFechaRegistroCliente.setCellValueFactory(new PropertyValueFactory<>("fechaRegistro"));
    }

    private void configurarTablasConsultas() {
        colNombreClienteFacturacion.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colTotalClienteFacturacion.setCellValueFactory(new PropertyValueFactory<>("totalFacturado"));

        colNombreCategoriaFacturacion.setCellValueFactory(new PropertyValueFactory<>("nombreCategoria"));
        colTotalCategoriaFacturacion.setCellValueFactory(new PropertyValueFactory<>("totalFacturado"));

        colNombreProductoVendido.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
        colCantidadVendida.setCellValueFactory(new PropertyValueFactory<>("cantidadVendida"));
        colTotalProductoVendido.setCellValueFactory(new PropertyValueFactory<>("totalFacturado"));

        colNombreProductoStock.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTipoProductoStock.setCellValueFactory(new PropertyValueFactory<>("tipoProducto"));
        colStockProducto.setCellValueFactory(new PropertyValueFactory<>("stock"));

        colNombreResumenCategoria.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTipoResumenCategoria.setCellValueFactory(new PropertyValueFactory<>("tipoProducto"));
        colPrecioResumenCategoria.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStockResumenCategoria.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colCompaniaResumenCategoria.setCellValueFactory(new PropertyValueFactory<>("compania"));
        colCategoriaResumenCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colTotalResumenCategoria.setCellValueFactory(new PropertyValueFactory<>("totalRecaudadoCategoria"));
    }

    private void cargarCatalogo() {
        tablaCatalogo.setItems(FXCollections.observableArrayList(
                repositorioProductoDAO.getList()
        ));
    }

    private void cargarClientes() {
        ObservableList<Cliente> clientes = FXCollections.observableArrayList(
                repositorioClienteDAO.getList()
        );
        tablaClientes.setItems(clientes);
    }

    private void cargarFacturacionCliente() {
        tablaFacturacionCliente.setItems(FXCollections.observableArrayList(
                repositorioConsultasDAO.getFacturacionPorCliente()
        ));
    }

    private void cargarResumenInventarioCategoria() {
        tablaResumenProductoCategoria.setItems(FXCollections.observableArrayList(
                repositorioConsultasDAO.getResumenProductosPorCategoria()
        ));
    }

    private void cargarCategoriasFormulario() {
        categorias = repositorioCategoriaDAO.getList();
        comboCategoriaProducto.getItems().clear();
        comboCategoriaProducto.getItems().addAll(categorias);
    }

    private void cargarProductosFormulario() {
        productos = repositorioProductoDAO.getList();
        posicionProductoActual = 0;

        if (!productos.isEmpty()) {
            mostrarProductoFormulario();
            lblMensajeProducto.setText("Productos cargados correctamente.");
        } else {
            limpiarFormularioProducto();
            lblMensajeProducto.setText("No hay productos registrados.");
        }
    }

    private void mostrarProductoFormulario() {
        Producto p = productos.get(posicionProductoActual);

        txtIdProducto.setText(String.valueOf(p.getIdProducto()));
        txtNombreProducto.setText(p.getNombre());
        txtDescripcionProducto.setText(p.getDescripcion());
        txtPrecioProducto.setText(String.valueOf(p.getPrecio()));
        txtStockProducto.setText(String.valueOf(p.getStock()));
        txtTipoProducto.setText(p.getTipoProducto());
        txtTallaProducto.setText(p.getTalla());
        txtCompaniaProducto.setText(p.getCompania());
        txtIdProveedorProducto.setText(String.valueOf(p.getIdProveedor()));

        comboCategoriaProducto.getSelectionModel().clearSelection();

        for (Categoria c : categorias) {
            if (c.getIdCategoria() == p.getIdCategoria()) {
                comboCategoriaProducto.getSelectionModel().select(c);
                break;
            }
        }
    }

    private void limpiarFormularioProducto() {
        txtIdProducto.clear();
        txtNombreProducto.clear();
        txtDescripcionProducto.clear();
        txtPrecioProducto.clear();
        txtStockProducto.clear();
        txtTipoProducto.clear();
        txtTallaProducto.clear();
        txtCompaniaProducto.clear();
        txtIdProveedorProducto.clear();
        comboCategoriaProducto.getSelectionModel().clearSelection();
    }

    public void primeroProducto(ActionEvent actionEvent) {
        if (!productos.isEmpty()) {
            posicionProductoActual = 0;
            mostrarProductoFormulario();
        }
    }

    public void anteriorProducto(ActionEvent actionEvent) {
        if (!productos.isEmpty() && posicionProductoActual > 0) {
            posicionProductoActual--;
            mostrarProductoFormulario();
        }
    }

    public void siguienteProducto(ActionEvent actionEvent) {
        if (!productos.isEmpty() && posicionProductoActual < productos.size() - 1) {
            posicionProductoActual++;
            mostrarProductoFormulario();
        }
    }

    public void ultimoProducto(ActionEvent actionEvent) {
        if (!productos.isEmpty()) {
            posicionProductoActual = productos.size() - 1;
            mostrarProductoFormulario();
        }
    }

    public void nuevoProducto(ActionEvent actionEvent) {
        limpiarFormularioProducto();
        txtIdProducto.setText(String.valueOf(repositorioProductoDAO.newIdProduct()));
        lblMensajeProducto.setText("Introduce los datos del nuevo producto.");
    }

    public void guardarProducto(ActionEvent actionEvent) {
        try {
            Categoria categoria = comboCategoriaProducto.getValue();

            if (categoria == null) {
                lblMensajeProducto.setText("Debes seleccionar una categoría.");
                return;
            }

            Producto p = new Producto();

            int idProducto = Integer.parseInt(txtIdProducto.getText());
            double precio = Double.parseDouble(txtPrecioProducto.getText());
            int stock = Integer.parseInt(txtStockProducto.getText());
            int idProveedor = Integer.parseInt(txtIdProveedorProducto.getText());

            p.setIdProducto(idProducto);
            p.setNombre(txtNombreProducto.getText());
            p.setDescripcion(txtDescripcionProducto.getText());
            p.setPrecio(precio);
            p.setStock(stock);
            p.setTipoProducto(txtTipoProducto.getText());
            p.setTalla(txtTallaProducto.getText());
            p.setCompania(txtCompaniaProducto.getText());
            p.setIdCategoria(categoria.getIdCategoria());
            p.setIdProveedor(idProveedor);

            boolean existe = repositorioProductoDAO.findById(idProducto) != null;
            boolean resultado;

            if (existe) {
                resultado = repositorioProductoDAO.update(p);
            } else {
                resultado = repositorioProductoDAO.add(p);
            }

            if (resultado) {
                lblMensajeProducto.setText("Producto guardado correctamente.");
                cargarProductosFormulario();
                cargarCatalogo();
            } else {
                lblMensajeProducto.setText("No se ha podido guardar el producto.");
            }

        } catch (NumberFormatException e) {
            lblMensajeProducto.setText("ID, precio, stock o proveedor no son válidos.");
        }
    }

    public void borrarProducto(ActionEvent actionEvent) {
        try {
            int idProducto = Integer.parseInt(txtIdProducto.getText());
            boolean borrado = repositorioProductoDAO.remove(idProducto);

            if (borrado) {
                lblMensajeProducto.setText("Producto borrado correctamente.");
                cargarProductosFormulario();
                cargarCatalogo();
            } else {
                lblMensajeProducto.setText("No se ha podido borrar el producto.");
            }

        } catch (NumberFormatException e) {
            lblMensajeProducto.setText("ID de producto no válido.");
        }
    }

    public void actualizarProductos(ActionEvent actionEvent) {
        cargarCategoriasFormulario();
        cargarProductosFormulario();
        cargarCatalogo();
        lblMensajeProducto.setText("Datos actualizados correctamente.");
    }

    public void sugerirNombreIA(ActionEvent actionEvent) {
        String tipo = txtTipoIA.getText();
        String franquicia = txtFranquiciaProducto.getText();

        if (tipo.isBlank() || franquicia.isBlank()) {
            lblMensajeProducto.setText("Introduce tipo de producto y franquicia.");
            return;
        }

        lblMensajeProducto.setText("Generando nombre con IA...");

        String nombreSugerido = llmService.sugerirNombreProducto(tipo, franquicia);

        txtNombreProducto.setText(nombreSugerido);
        lblMensajeProducto.setText("Nombre sugerido por IA.");
        panelIA.setVisible(false);
    }
}
package gui;

import entidades.Espectaculo;
import entidades.Usuario;
import entidades.Venta;
import service.ServiceEspectaculo;
import service.ServiceVenta;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ReporteVentaAdministrador extends JPanel {

    //ATRIBUTOS
    private PanelManager panelManager;
    private JTable jTable;
    private DefaultTableModel contenido;
    private JScrollPane scrollPane;
    private JButton btnInicio, btnFiltrar;
    private ServiceVenta service = new ServiceVenta();
    private ServiceEspectaculo serviceEspectaculo = new ServiceEspectaculo();

    private JComboBox<Espectaculo> comboEspectaculos;
    private JFormattedTextField txtFechaDesde, txtFechaHasta;
    private JLabel lblTotalRecaudado;

    //Máscara para fecha
    private DateTimeFormatter formatterFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private DateTimeFormatter formatterTabla = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    //CONSTRUCTOR
    public ReporteVentaAdministrador(PanelManager panelManager) {
        this.panelManager = panelManager;
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        armarTablaReporte();
    }

    //MÉTODOS
    //Armar tabla reporte
    public void armarTablaReporte() {
        setLayout(new BorderLayout());

        contenido = new DefaultTableModel();
        jTable = new JTable(contenido);
        scrollPane = new JScrollPane();
        scrollPane.setViewportView(jTable);

        JLabel titulo = new JLabel("Reporte de Ventas - Administrador", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(new EmptyBorder(10, 0, 20, 0));
        add(titulo, BorderLayout.NORTH);

        contenido.addColumn("ID");
        contenido.addColumn("Vendedor");
        contenido.addColumn("Cliente");
        contenido.addColumn("Cantidad");
        contenido.addColumn("Espectáculo");
        contenido.addColumn("Estadio");
        contenido.addColumn("Ubicación");
        contenido.addColumn("Fecha venta");
        contenido.addColumn("Precio total");

        //Panel de filtros
        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        comboEspectaculos = new JComboBox<>();
        cargarEspectaculos();
        panelFiltros.add(comboEspectaculos);

        try {
            MaskFormatter mascaraFecha = new MaskFormatter("##/##/####");
            mascaraFecha.setPlaceholderCharacter('_');
            txtFechaDesde = new JFormattedTextField(mascaraFecha);
            txtFechaDesde.setColumns(8);
            txtFechaHasta = new JFormattedTextField(mascaraFecha);
            txtFechaHasta.setColumns(8);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar campos de fecha.");
        }

        panelFiltros.add(new JLabel("Desde (dd/MM/yyyy):"));
        panelFiltros.add(txtFechaDesde);
        panelFiltros.add(new JLabel("Hasta (dd/MM/yyyy):"));
        panelFiltros.add(txtFechaHasta);

        btnFiltrar = new JButton("Filtrar");
        panelFiltros.add(btnFiltrar);

        btnInicio = new JButton("Volver al inicio");
        panelFiltros.add(btnInicio);

        add(panelFiltros, BorderLayout.NORTH);

        //Calcula el total recaudado para las ventas filtradas
        lblTotalRecaudado = new JLabel("Total recaudado: $0", SwingConstants.RIGHT);
        lblTotalRecaudado.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotalRecaudado.setBorder(new EmptyBorder(10, 10, 10, 10));

        add(lblTotalRecaudado, BorderLayout.SOUTH);

        btnFiltrar.addActionListener(e -> cargarReporte());

        btnInicio.addActionListener(e -> panelManager.mostrar(1));

        add(scrollPane, BorderLayout.CENTER);

        limpiarReporte();
    }

    //Cargar espectáculos
    private void cargarEspectaculos() {
        comboEspectaculos.removeAllItems();
        comboEspectaculos.addItem(new Espectaculo(0, "Seleccioná un espectáculo..."));
        try {
            ArrayList<Espectaculo> lista = serviceEspectaculo.consultarTodos();
            for (Espectaculo esp : lista) {
                comboEspectaculos.addItem(esp);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar espectáculos: " + e.getMessage());
        }
    }

    //Cargar reporte
    private void cargarReporte() {
        try {
            limpiarReporte();

            Espectaculo seleccionado = (Espectaculo) comboEspectaculos.getSelectedItem();
            int idEspectaculo = (seleccionado.getIdEspectaculo() == 0) ? -1 : seleccionado.getIdEspectaculo();

            LocalDate desde = txtFechaDesde.getText().contains("_")
                    ? LocalDate.of(2000, 1, 1)
                    : LocalDate.parse(txtFechaDesde.getText(), formatterFecha);

            LocalDate hasta = txtFechaHasta.getText().contains("_")
                    ? LocalDate.now()
                    : LocalDate.parse(txtFechaHasta.getText(), formatterFecha);

            LocalDateTime desdeLDT = desde.atStartOfDay();
            LocalDateTime hastaLDT = hasta.atTime(23, 59, 59);

            ArrayList<Venta> ventas = service.consultarPorEspectaculoYFecha(idEspectaculo, desdeLDT, hastaLDT);

            double totalRecaudado = 0;

            if (ventas.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No se encontraron ventas con ese filtro.");
            }

            for (Venta v : ventas) {
                Object[] fila = new Object[9];
                fila[0] = v.getIdVenta();
                fila[1] = v.getUsuario().getNombre();
                fila[2] = v.getClienteNombre();
                fila[3] = v.getCantidadEntradas();
                fila[4] = v.getEspectaculo().getNombre();
                fila[5] = v.getEstadio().getNombre();
                fila[6] = v.getUbicacion().getNombre();
                fila[7] = v.getFecha().format(formatterTabla);
                fila[8] = "$" + v.getPrecioTotal();
                totalRecaudado += v.getPrecioTotal();
                contenido.addRow(fila);
            }

            lblTotalRecaudado.setText("Total recaudado: $" + String.format("%.2f", totalRecaudado));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar ventas: " + ex.getMessage());
        }
    }

    //Limpiar reporte
    private void limpiarReporte() {
        try {
            int cantFilas = contenido.getRowCount() - 1;
            for (int i = cantFilas; i >= 0; i--) {
                contenido.removeRow(i);
            }
            lblTotalRecaudado.setText("Total recaudado: $0");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al limpiar reporte: " + ex.getMessage());
        }
    }
}



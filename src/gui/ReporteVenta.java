package gui;

import entidades.Usuario;
import entidades.Venta;
import service.ServiceVenta;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ReporteVenta extends JPanel {

    //ATRIBUTOS
    private PanelManager panelManager;
    private JTable jTable;
    private DefaultTableModel contenido;
    private JScrollPane scrollPane;
    JButton btnInicio, btnEliminar, btnModificar, btnCrear;
    ServiceVenta service = new ServiceVenta();
    private Usuario usuarioLogueado;

    //CONSTRUCTOR
    public ReporteVenta(PanelManager panelManager, Usuario usuarioLogueado) {
        this.panelManager = panelManager;
        this.usuarioLogueado = usuarioLogueado;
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

        JLabel titulo = new JLabel("Reporte de Ventas", SwingConstants.CENTER);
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

        cargarReporte();

        btnInicio = new JButton("Volver al inicio");
        btnCrear = new JButton("Registrar nueva");
        btnEliminar = new JButton("Eliminar seleccionada");
        btnModificar = new JButton("Modificar seleccionada");


        //Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.add(btnCrear);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnInicio);

        add(panelBotones, BorderLayout.SOUTH);

        //Acción de botón VOLVER AL INICIO
        btnInicio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(1);
            }
        });

        //Acción de botón CREAR
        btnCrear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(11);
            }
        });

        //Acción de botón ELIMINAR
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (contenido.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(null, "No hay ventas existentes.");
                    return;
                }

                int filaSeleccionada = jTable.getSelectedRow();
                if (filaSeleccionada >= 0) {
                    int id = (int) jTable.getValueAt(filaSeleccionada, 0);
                    int confirmacion = JOptionPane.showConfirmDialog(null, "¿Estás seguro de que querés eliminar esta venta?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
                    if (confirmacion == JOptionPane.YES_OPTION) {
                        try {
                            service.eliminar(id);
                            cargarReporte();
                            JOptionPane.showMessageDialog(null, "Venta eliminada con éxito");
                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(null, "Error al eliminar: " + ex.getMessage());
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Seleccioná una venta para eliminar");
                }
            }
        });

        //Acción de botón MODIFICAR
        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (contenido.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(null, "No hay ventas existentes.");
                    return;
                }

                int filaSeleccionada = jTable.getSelectedRow();
                if (filaSeleccionada >= 0) {
                    int id = (int) jTable.getValueAt(filaSeleccionada, 0);
                    panelManager.mostrar(11, id);
                } else {
                    JOptionPane.showMessageDialog(null, "Seleccioná una venta para modificar");
                }
            }
        });

        add(scrollPane, BorderLayout.CENTER);
    }

    //Cargar reporte
    private void cargarReporte() {
        try {
            limpiarReporte();
            ArrayList<Venta> ventas = service.consultarPorIdUsuario(usuarioLogueado.getIdUsuario());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            for (Venta v : ventas) {
                Object[] fila = new Object[9];
                fila[0] = v.getIdVenta();
                fila[1] = v.getUsuario().getNombre();
                fila[2] = v.getClienteNombre();
                fila[3] = v.getCantidadEntradas();
                fila[4] = v.getEspectaculo().getNombre();
                fila[5] = v.getEstadio().getNombre();
                fila[6] = v.getUbicacion().getNombre();
                fila[7] = v.getFecha().format(formatter);
                fila[8] = "$" + v.getPrecioTotal();
                contenido.addRow(fila);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar ventas: " + ex.getMessage());
        }
    }

    //Limpiar reporte
    private void limpiarReporte() {
        try {
            int cantFilas = contenido.getRowCount() - 1;
            int i;
            for(i=cantFilas; i>=0; i--) {
                contenido.removeRow(i);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar ventas: " + ex.getMessage());
        }
    }

}

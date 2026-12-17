package gui;

import entidades.Estadio;
import service.ServiceEstadio;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ReporteEstadio extends JPanel {

    //ATRIBUTOS
    private PanelManager panelManager;
    private JTable jTable;
    private DefaultTableModel contenido;
    private JScrollPane scrollPane;
    private JButton btnInicio, btnEliminar, btnModificar, btnCrear;
    private ServiceEstadio service = new ServiceEstadio();

    //CONSTRUCTOR
    public ReporteEstadio(PanelManager panelManager) {
        this.panelManager = panelManager;
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        armarTablaReporte();
    }

    //MÉTODOS
    //Armar tabla reporte
    private void armarTablaReporte() {
        setLayout(new BorderLayout());

        contenido = new DefaultTableModel();
        jTable = new JTable(contenido) {
            @Override
            public Class<?> getColumnClass(int column) {
                if (column == 3) {
                    return ImageIcon.class;  //Para que la columna de la foto se muestre como imagen
                }
                return Object.class;
            }
        };
        jTable.setRowHeight(55);
        scrollPane = new JScrollPane(jTable);

        JLabel titulo = new JLabel("Reporte de Estadios", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(new EmptyBorder(10, 0, 20, 0));
        add(titulo, BorderLayout.NORTH);

        contenido.addColumn("ID");
        contenido.addColumn("Nombre");
        contenido.addColumn("Capacidad");
        contenido.addColumn("Foto");

        cargarReporte();

        btnInicio = new JButton("Volver al inicio");
        btnCrear = new JButton("Crear nuevo");
        btnEliminar = new JButton("Eliminar seleccionado");
        btnModificar = new JButton("Modificar seleccionado");

        //Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.add(btnCrear);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnInicio);

        add(panelBotones, BorderLayout.SOUTH);
        add(scrollPane, BorderLayout.CENTER);

        //Acción de botón INICIO
        btnInicio.addActionListener(e -> panelManager.mostrar(1));

        //Acción de botón CREAR
        btnCrear.addActionListener(e -> panelManager.mostrar(5));

        //Acción de botón ELIMINAR
        btnEliminar.addActionListener(e -> {
            if (contenido.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "No hay estadios existentes.");
                return;
            }
            int filaSeleccionada = jTable.getSelectedRow();
            if (filaSeleccionada >= 0) {
                int id = (int) jTable.getValueAt(filaSeleccionada, 0);
                int confirmacion = JOptionPane.showConfirmDialog(null, "¿Estás seguro de que querés eliminar este estadio?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
                if (confirmacion == JOptionPane.YES_OPTION) {
                    try {
                        service.eliminar(id);
                        cargarReporte();
                        JOptionPane.showMessageDialog(null, "Estadio eliminado con éxito");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error al eliminar: " + ex.getMessage());
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "Seleccioná un estadio para eliminar");
            }
        });

        //Acción de botón MODIFICAR
        btnModificar.addActionListener(e -> {
            if (contenido.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "No hay estadios existentes.");
                return;
            }
            int filaSeleccionada = jTable.getSelectedRow();
            if (filaSeleccionada >= 0) {
                int id = (int) jTable.getValueAt(filaSeleccionada, 0);
                panelManager.mostrar(5, id);
            } else {
                JOptionPane.showMessageDialog(null, "Seleccioná un estadio para modificar");
            }
        });
    }

    //Cargar reporte
    private void cargarReporte() {
        try {
            limpiarReporte();
            ArrayList<Estadio> estadios = service.consultarTodos();
            for (Estadio e : estadios) {
                Object[] fila = new Object[4];
                fila[0] = e.getIdEstadio();
                fila[1] = e.getNombre();
                fila[2] = e.getCapacidad();

                //Crear icono para la miniatura de la foto
                ImageIcon icono = null;
                if (e.getFoto() != null && !e.getFoto().isEmpty()) {
                    icono = new ImageIcon(new ImageIcon(e.getFoto()).getImage().getScaledInstance(80, 50, Image.SCALE_SMOOTH));
                }
                fila[3] = icono;

                contenido.addRow(fila);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar estadios: " + ex.getMessage());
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
            JOptionPane.showMessageDialog(null, "Error al cargar estadios: " + ex.getMessage());
        }
    }
}


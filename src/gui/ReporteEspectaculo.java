package gui;

import service.ServiceEspectaculo;
import entidades.Espectaculo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ReporteEspectaculo extends JPanel {

    //ATRIBUTOS
    private PanelManager panelManager;
    private JTable jTable;
    private DefaultTableModel contenido;
    private JScrollPane scrollPane;
    JButton btnInicio, btnEliminar, btnModificar, btnCrear;
    ServiceEspectaculo service = new ServiceEspectaculo();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"); //Máscara

    //CONSTRUCTOR
    public ReporteEspectaculo(PanelManager panelManager) {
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

        JLabel titulo = new JLabel("Reporte de Espectáculos", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(new EmptyBorder(10, 0, 20, 0));
        add(titulo, BorderLayout.NORTH);

        contenido.addColumn("ID");
        contenido.addColumn("Nombre");
        contenido.addColumn("Fecha y Hora");
        contenido.addColumn("Estadio");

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
                panelManager.mostrar(3);
            }
        });

        //Acción de botón ELIMINAR
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (contenido.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(null, "No hay espectáculos existentes.");
                    return;
                }

                int filaSeleccionada = jTable.getSelectedRow();
                if (filaSeleccionada >= 0) {
                    int id = (int) jTable.getValueAt(filaSeleccionada, 0);
                    int confirmacion = JOptionPane.showConfirmDialog(null, "¿Estás seguro de que querés eliminar este espectáculo?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
                    if (confirmacion == JOptionPane.YES_OPTION) {
                        try {
                            service.eliminar(id);
                            cargarReporte();
                            JOptionPane.showMessageDialog(null, "Espectáculo eliminado con éxito");
                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(null, "Error al eliminar: " + ex.getMessage());
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Seleccioná un espectáculo para eliminar");
                }
            }
        });

        //Acción de botón MODIFICAR
        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (contenido.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(null, "No hay espectáculos existentes.");
                    return;
                }

                int filaSeleccionada = jTable.getSelectedRow();
                if (filaSeleccionada >= 0) {
                    int id = (int) jTable.getValueAt(filaSeleccionada, 0);
                    panelManager.mostrar(3, id);
                } else {
                    JOptionPane.showMessageDialog(null, "Seleccioná un espectáculo para modificar");
                }
            }
        });

        add(scrollPane, BorderLayout.CENTER);
    }

    //Cargar reporte
    private void cargarReporte() {
        try {
            limpiarReporte();
            ArrayList<Espectaculo> espectaculos = service.consultarTodos();
            for (Espectaculo e : espectaculos) {
                Object[] fila = new Object[5];
                fila[0] = e.getIdEspectaculo();
                fila[1] = e.getNombre();
                fila[2] = e.getFechaHora().format(formatter);
                fila[3] = e.getEstadio().getNombre();
                contenido.addRow(fila);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar espectáculos: " + ex.getMessage());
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
            JOptionPane.showMessageDialog(null, "Error al cargar espectáculos: " + ex.getMessage());
        }
    }
}

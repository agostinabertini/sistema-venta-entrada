package gui;

import service.ServiceUsuario;
import entidades.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ReporteUsuario extends JPanel {

    //ATRIBUTOS
    private PanelManager panelManager;
    private JTable jTable;
    private DefaultTableModel contenido;
    private JScrollPane scrollPane;
    JButton btnInicio, btnEliminar, btnModificar, btnCrear;
    ServiceUsuario service = new ServiceUsuario();

    //CONSTRUCTOR
    public ReporteUsuario(PanelManager panelManager) {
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

        JLabel titulo = new JLabel("Reporte de Usuarios", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(new EmptyBorder(10, 0, 20, 0));
        add(titulo, BorderLayout.NORTH);

        contenido.addColumn("ID");
        contenido.addColumn("Nombre");
        contenido.addColumn("Email");
        contenido.addColumn("Username");
        contenido.addColumn("Rol");

        //Agrando las columnas
        jTable.getColumnModel().getColumn(1).setPreferredWidth(400);
        jTable.getColumnModel().getColumn(2).setPreferredWidth(400);
        jTable.getColumnModel().getColumn(3).setPreferredWidth(200);
        jTable.getColumnModel().getColumn(4).setPreferredWidth(300);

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
                panelManager.mostrar(9);
            }
        });

        //Acción de botón ELIMINAR
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (contenido.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(null, "No hay usuarios existentes.");
                    return;
                }

                int filaSeleccionada = jTable.getSelectedRow();
                if (filaSeleccionada >= 0) {
                    int id = (int) jTable.getValueAt(filaSeleccionada, 0);
                    int confirmacion = JOptionPane.showConfirmDialog(null, "¿Estás seguro de que querés eliminar este usuario?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
                    if (confirmacion == JOptionPane.YES_OPTION) {
                        try {
                            service.eliminar(id);
                            cargarReporte();
                            JOptionPane.showMessageDialog(null, "Usuario eliminado con éxito");
                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(null, "Error al eliminar: " + ex.getMessage());
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Seleccioná un usuario para eliminar");
                }
            }
        });

        //Acción de botón MODIFICAR
        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (contenido.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(null, "No hay usuarios existentes.");
                    return;
                }

                int filaSeleccionada = jTable.getSelectedRow();
                if (filaSeleccionada >= 0) {
                    int id = (int) jTable.getValueAt(filaSeleccionada, 0);
                    panelManager.mostrar(9, id);
                } else {
                    JOptionPane.showMessageDialog(null, "Seleccioná un usuario para modificar");
                }
            }
        });

        add(scrollPane, BorderLayout.CENTER);
    }

    //Cargar reporte
    private void cargarReporte() {
        try {
            limpiarReporte();
            ArrayList<Usuario> usuarios = service.consultarTodos();
            for (Usuario u : usuarios) {
                Object[] fila = new Object[5];
                fila[0] = u.getIdUsuario();
                fila[1] = u.getNombre();
                fila[2] = u.getEmail();
                fila[3] = u.getUsername();
                fila[4] = u.getRol();
                contenido.addRow(fila);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar usuarios: " + ex.getMessage());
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
            JOptionPane.showMessageDialog(null, "Error al cargar usuarios: " + ex.getMessage());
        }
    }
}
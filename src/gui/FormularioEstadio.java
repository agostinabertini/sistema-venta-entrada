package gui;

import entidades.Estadio;
import service.ServiceEstadio;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;


public class FormularioEstadio extends JPanel {

    //ATRIBUTOS
    private ServiceEstadio serviceEstadio;
    private PanelManager panel;
    private JPanel formularioEstadio;

    //Atributos parte Estadio
    private JLabel jLabelNombre, jLabelCapacidad, jLabelCapacidadValor, jLabelMiniaturaFoto;
    private JTextField jTextFieldNombre;
    private JButton btnGrabar, btnVolver, btnSeleccionarFoto;
    private String rutaFotoSeleccionada;

    //Atributo parte Ubicaciones
    private JTable jTableUbicaciones;
    private DefaultTableModel contenidoUbicaciones;
    private JScrollPane scrollPaneUbicaciones;
    private JButton btnAgregarUbicacion, btnModificarUbicacion, btnEliminarUbicacion;

    //CONSTRUCTOR
    public FormularioEstadio(PanelManager panel, int idEstadio) {
        this.panel = panel;
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        armarFormulario(idEstadio);
    }

    //MÉTODOS
    //Armar formulario
    public void armarFormulario(int idEstadio) {
        serviceEstadio = new ServiceEstadio();

        formularioEstadio = new JPanel(new GridLayout(3, 2, 10, 10)); // ahora tiene 3 filas
        jLabelNombre = new JLabel("Nombre:");
        jTextFieldNombre = new JTextField(20);
        jLabelCapacidad = new JLabel("Capacidad:");
        jLabelCapacidadValor = new JLabel("Vacio");

        // Panel horizontal para botón + miniatura
        JPanel panelFoto = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnSeleccionarFoto = new JButton("Seleccionar foto");
        btnSeleccionarFoto.addActionListener(e -> seleccionarFotoEstadio());
        jLabelMiniaturaFoto = new JLabel();
        jLabelMiniaturaFoto.setPreferredSize(new Dimension(100, 60));
        jLabelMiniaturaFoto.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panelFoto.add(btnSeleccionarFoto);
        panelFoto.add(jLabelMiniaturaFoto);

        // Botones
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        btnGrabar = new JButton();
        btnVolver = new JButton("Volver");
        panelBotones.add(btnGrabar);
        panelBotones.add(btnVolver);

        // Agrego los campos al formulario
        formularioEstadio.add(jLabelNombre);
        formularioEstadio.add(jTextFieldNombre);
        formularioEstadio.add(jLabelCapacidad);
        formularioEstadio.add(jLabelCapacidadValor);
        formularioEstadio.add(panelFoto);
        formularioEstadio.add(new JLabel());

        //PANEL DE REPORTE DE UBICACIONES ---------------------------------------------------------------------------
        JPanel panelUbicaciones = new JPanel(new BorderLayout(10, 10));
        panelUbicaciones.setBorder(BorderFactory.createTitledBorder("Ubicaciones del estadio"));

        contenidoUbicaciones = new DefaultTableModel();
        jTableUbicaciones = new JTable(contenidoUbicaciones) {
            @Override
            public Class<?> getColumnClass(int column) {
                if (column == 4) { // La columna "Foto"
                    return ImageIcon.class;
                }
                return Object.class;
            }
        };
        jTableUbicaciones.setRowHeight(80);
        scrollPaneUbicaciones = new JScrollPane(jTableUbicaciones);

        contenidoUbicaciones.addColumn("ID");
        contenidoUbicaciones.addColumn("Nombre");
        contenidoUbicaciones.addColumn("Precio");
        contenidoUbicaciones.addColumn("Capacidad");
        contenidoUbicaciones.addColumn("Foto");

        panelUbicaciones.add(scrollPaneUbicaciones, BorderLayout.CENTER);

        //Panel de botones
        JPanel botonesUbicacion = new JPanel(new FlowLayout());
        btnAgregarUbicacion = new JButton("Agregar ubicación");
        btnModificarUbicacion = new JButton("Modificar ubicación");
        btnEliminarUbicacion = new JButton("Eliminar ubicación");

        botonesUbicacion.add(btnAgregarUbicacion);
        botonesUbicacion.add(btnModificarUbicacion);
        botonesUbicacion.add(btnEliminarUbicacion);

        panelUbicaciones.add(botonesUbicacion, BorderLayout.SOUTH);

        //Acción de botón CREAR UBICACIÓN
        btnAgregarUbicacion.addActionListener(e -> {
            panel.setEstadioSeleccionadoId(idEstadio);
            panel.mostrar(6);
        });

        //Acción de botón MODIFICAR UBICACIÓN
        btnModificarUbicacion.addActionListener(e -> {
            int filaSeleccionada = jTableUbicaciones.getSelectedRow();
            if (filaSeleccionada >= 0) {
                int idUbicacion = (int) jTableUbicaciones.getValueAt(filaSeleccionada, 0);
                panel.setEstadioSeleccionadoId(idEstadio);
                panel.mostrar(7, idUbicacion);
            } else {
                JOptionPane.showMessageDialog(null, "Seleccioná una ubicación para modificar");
            }
        });

        //Acción de botón ELIMINAR UBICACIÓN
        btnEliminarUbicacion.addActionListener(e -> {
            int filaSeleccionada = jTableUbicaciones.getSelectedRow();
            if (filaSeleccionada >= 0) {
                int idUbicacion = (int) jTableUbicaciones.getValueAt(filaSeleccionada, 0);
                int confirmacion = JOptionPane.showConfirmDialog(this, "¿Eliminar esta ubicación?", "Confirmación", JOptionPane.YES_NO_OPTION);
                if (confirmacion == JOptionPane.YES_OPTION) {
                    try {
                        new service.ServiceUbicacion().eliminar(idUbicacion);
                        cargarUbicaciones(idEstadio);
                        jLabelCapacidadValor.setText(String.valueOf(serviceEstadio.consultar(idEstadio).getCapacidad()));
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error al eliminar: " + ex.getMessage());
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "Seleccioná una ubicación para eliminar");
            }
        });

        //Solo mostrar las ubicaciones si el estadio ya existe
        if (idEstadio != 0) {
            add(panelUbicaciones, BorderLayout.NORTH);
            cargarUbicaciones(idEstadio);
        }

        // -------------------------------------------------------------------------------------------------------------
        //Panel general que contiene formulario y ubicaciones
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.add(formularioEstadio);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 20)));  // Espacio
        panelCentral.add(panelFoto);

        if (idEstadio != 0) {
            panelCentral.add(Box.createRigidArea(new Dimension(0, 20))); // Espacio
            panelCentral.add(panelUbicaciones);
            cargarUbicaciones(idEstadio);
        }

        //Layout general
        setLayout(new BorderLayout(20, 20));
        add(panelCentral, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        //Acción de botón GRABAR
        if (idEstadio == 0) {
            btnGrabar.setText("Crear");
            btnGrabar.addActionListener(e -> {
                Estadio estadio = new Estadio();
                estadio.setNombre(jTextFieldNombre.getText());
                estadio.setFoto(rutaFotoSeleccionada);

                try {
                    serviceEstadio.insertar(estadio);
                    JOptionPane.showMessageDialog(null, "Estadio guardado con éxito");
                    panel.mostrar(4);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            });
        } else { //Acción de botón MODIFICAR
            try {
                Estadio estadioActual = serviceEstadio.consultar(idEstadio);

                jTextFieldNombre.setText(estadioActual.getNombre());

                //FOTO
                rutaFotoSeleccionada = estadioActual.getFoto();
                if (rutaFotoSeleccionada != null) {
                    ImageIcon icono = new ImageIcon(new ImageIcon(rutaFotoSeleccionada).getImage().getScaledInstance(150, 100, Image.SCALE_SMOOTH));
                    jLabelMiniaturaFoto.setIcon(icono);
                }

                jLabelCapacidadValor.setText(Integer.toString(estadioActual.getCapacidad()));

                btnGrabar.setText("Modificar");
                btnGrabar.addActionListener(e -> {
                    estadioActual.setNombre(jTextFieldNombre.getText());
                    estadioActual.setFoto(rutaFotoSeleccionada);

                    try {
                        serviceEstadio.modificar(estadioActual);
                        JOptionPane.showMessageDialog(null, "Estadio modificado con éxito");
                        panel.mostrar(4);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                    }
                });

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al cargar espectáculo: " + e.getMessage());
            }
        }

        //Acción de botón VOLVER
        btnVolver.addActionListener(e -> panel.mostrar(4));
    }

    //Cargar ubicaciones
    private void cargarUbicaciones(int idEstadio) {
        try {
            contenidoUbicaciones.setRowCount(0); // Limpio
            serviceEstadio = new ServiceEstadio();
            Estadio estadio = serviceEstadio.consultar(idEstadio);

            if (estadio.getUbicaciones() != null) {
                for (int i = 0; i < estadio.getUbicaciones().size(); i++) {
                    var u = estadio.getUbicaciones().get(i);
                    ImageIcon miniatura = null;
                    if (u.getFoto() != null && !u.getFoto().isEmpty()) {
                        ImageIcon imagenOriginal = new ImageIcon(u.getFoto());
                        miniatura = new ImageIcon(imagenOriginal.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
                    }

                    Object[] fila = new Object[]{
                            u.getIdUbicacion(),
                            u.getNombre(),
                            u.getPrecio(),
                            u.getCapacidad(),
                            miniatura
                    };
                    contenidoUbicaciones.addRow(fila);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar ubicaciones: " + e.getMessage());
        }
    }

    //Seleccionar foto estadio
    private void seleccionarFotoEstadio() {
        JFileChooser fileChooser = new JFileChooser();
        int resultado = fileChooser.showOpenDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivoSeleccionado = fileChooser.getSelectedFile();
            rutaFotoSeleccionada = archivoSeleccionado.getAbsolutePath();

            //Miniatura
            ImageIcon icono = new ImageIcon(new ImageIcon(rutaFotoSeleccionada).getImage().getScaledInstance(150, 100, Image.SCALE_SMOOTH));
            jLabelMiniaturaFoto.setIcon(icono);
        }
    }

}
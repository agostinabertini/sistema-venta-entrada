package gui;

import entidades.Ubicacion;
import service.ServiceUbicacion;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;

public class FormularioUbicacion extends JPanel {

    // ATRIBUTOS
    private ServiceUbicacion serviceUbicacion;
    private PanelManager panel;
    private JPanel formularioUbicacion;

    private JLabel jLabelNombre, jLabelPrecio, jLabelCapacidad, jLabelMiniaturaFoto;
    private JTextField jTextFieldNombre, jTextFieldPrecio, jTextFieldCapacidad;
    private JButton btnGrabar, btnVolver, btnSeleccionarFoto;
    private String rutaFotoSeleccionada;

    private int idEstadio;  //para saber a qué estadio pertenece la ubicación

    //CONSTRUCTOR
    public FormularioUbicacion(PanelManager panel, int idUbicacion, int idEstadio) {
        this.panel = panel;
        this.idEstadio = idEstadio;
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        armarFormulario(idUbicacion);
    }

    //MÉTODOS
    //Armar formulario
    private void armarFormulario(int idUbicacion) {
        serviceUbicacion = new ServiceUbicacion();

        formularioUbicacion = new JPanel(new GridLayout(5, 2, 10, 10));
        jLabelNombre = new JLabel("Nombre:");
        jTextFieldNombre = new JTextField(20);

        jLabelPrecio = new JLabel("Precio:");
        jTextFieldPrecio = new JTextField(20);

        jLabelCapacidad = new JLabel("Capacidad:");
        jTextFieldCapacidad = new JTextField(20);

        //Panel para seleccionar foto (botón + miniatura)
        JPanel panelFoto = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnSeleccionarFoto = new JButton("Seleccionar foto");
        btnSeleccionarFoto.addActionListener(e -> seleccionarFotoUbicacion());
        jLabelMiniaturaFoto = new JLabel();
        jLabelMiniaturaFoto.setPreferredSize(new Dimension(100, 60));
        jLabelMiniaturaFoto.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panelFoto.add(btnSeleccionarFoto);
        panelFoto.add(jLabelMiniaturaFoto);

        //Panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        btnGrabar = new JButton();
        btnVolver = new JButton("Volver");
        panelBotones.add(btnGrabar);
        panelBotones.add(btnVolver);

        formularioUbicacion.add(jLabelNombre);
        formularioUbicacion.add(jTextFieldNombre);
        formularioUbicacion.add(jLabelPrecio);
        formularioUbicacion.add(jTextFieldPrecio);
        formularioUbicacion.add(jLabelCapacidad);
        formularioUbicacion.add(jTextFieldCapacidad);
        formularioUbicacion.add(panelFoto);
        formularioUbicacion.add(new JLabel());

        //Layout general
        setLayout(new BorderLayout(20, 20));
        add(formularioUbicacion, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        if (idUbicacion == 0) { //Acción de botón CREAR
            btnGrabar.setText("Crear");
            btnGrabar.addActionListener(e -> {
                Ubicacion ubicacion = new Ubicacion();
                ubicacion.setNombre(jTextFieldNombre.getText());
                try {
                    ubicacion.setPrecio(Double.parseDouble(jTextFieldPrecio.getText()));
                    ubicacion.setCapacidad(Integer.parseInt(jTextFieldCapacidad.getText()));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Precio y Capacidad deben ser números válidos");
                    return;
                }
                ubicacion.setFoto(rutaFotoSeleccionada);
                ubicacion.setIdEstadio(idEstadio);

                try {
                    serviceUbicacion.insertar(ubicacion);
                    JOptionPane.showMessageDialog(null, "Ubicación guardada con éxito");
                    panel.mostrar(5, idEstadio);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            });
        } else { //Acción de botón MODIFICAR
            try {
                Ubicacion ubicacionActual = serviceUbicacion.consultar(idUbicacion);

                jTextFieldNombre.setText(ubicacionActual.getNombre());
                jTextFieldPrecio.setText(String.valueOf(ubicacionActual.getPrecio()));
                jTextFieldCapacidad.setText(String.valueOf(ubicacionActual.getCapacidad()));

                //Parte de la FOTO
                rutaFotoSeleccionada = ubicacionActual.getFoto();
                if (rutaFotoSeleccionada != null) {
                    ImageIcon icono = new ImageIcon(new ImageIcon(rutaFotoSeleccionada).getImage().getScaledInstance(150, 100, Image.SCALE_SMOOTH));
                    jLabelMiniaturaFoto.setIcon(icono);
                }

                btnGrabar.setText("Modificar");
                btnGrabar.addActionListener(e -> {
                    ubicacionActual.setNombre(jTextFieldNombre.getText());
                    try {
                        ubicacionActual.setPrecio(Double.parseDouble(jTextFieldPrecio.getText()));
                        ubicacionActual.setCapacidad(Integer.parseInt(jTextFieldCapacidad.getText()));
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Precio y Capacidad deben ser números válidos");
                        return;
                    }
                    ubicacionActual.setFoto(rutaFotoSeleccionada);

                    try {
                        serviceUbicacion.modificar(ubicacionActual);
                        JOptionPane.showMessageDialog(null, "Ubicación modificada con éxito");
                        panel.mostrar(5, idEstadio); // Volver al formulario estadio con reporte actualizado
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                    }
                });

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error al cargar ubicación: " + ex.getMessage());
            }
        }

        //Acción de botón volver
        btnVolver.addActionListener(e -> panel.mostrar(5, idEstadio));
    }

    //Seleccionar foto de ubicación (igual que el de estadio)
    private void seleccionarFotoUbicacion() {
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

package gui;

import entidades.Espectaculo;
import entidades.Estadio;
import service.ServiceEspectaculo;
import service.ServiceEstadio;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FormularioEspectaculo extends JPanel {

    //ATRIBUTOS
    private ServiceEspectaculo serviceEspectaculo;
    private PanelManager panel;
    private JPanel formularioEspectaculo;

    private JLabel jLabelNombre, jLabelFechaHora;
    private JTextField jTextFieldNombre;
    private JFormattedTextField jFormattedFechaHora;
    private JComboBox<Estadio> jComboBoxEstadios;
    private JButton btnGrabar, btnVolver;

    //CONSTRUCTOR
    public FormularioEspectaculo(PanelManager panel, int idEspectaculo) {
        this.panel = panel;
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        armarFormulario(idEspectaculo);
    }

    //MÉTODOS
    //Armar formulario
    public void armarFormulario(int idEspectaculo) {
        serviceEspectaculo = new ServiceEspectaculo();

        formularioEspectaculo = new JPanel(new GridLayout(3, 2, 10, 10)); // ahora tiene 3 filas
        jLabelNombre = new JLabel("Nombre:");
        jTextFieldNombre = new JTextField(20);

        jLabelFechaHora = new JLabel("Fecha y Hora (yyyy-MM-dd HH:mm):");
        try {
            MaskFormatter formatter = new MaskFormatter("####-##-## ##:##");
            formatter.setPlaceholderCharacter('_');
            jFormattedFechaHora = new JFormattedTextField(formatter);
        } catch (Exception e) {
            jFormattedFechaHora = new JFormattedTextField();
        }

        //Panel botones
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        btnGrabar = new JButton();
        btnVolver = new JButton("Volver");
        panelBotones.add(btnGrabar);
        panelBotones.add(btnVolver);

        //ComboBox de estadios
        jComboBoxEstadios = new JComboBox<>();
        try {
            List<Estadio> estadios = new ServiceEstadio().consultarTodos();
            if (estadios.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay estadios disponibles. Por favor, crea un estadio antes.");
                btnGrabar.setEnabled(false);
            } else {
                for (Estadio e : estadios) {
                    jComboBoxEstadios.addItem(e);
                }
                btnGrabar.setEnabled(true);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar estadios: " + e.getMessage());
        }

        formularioEspectaculo.add(jLabelNombre);
        formularioEspectaculo.add(jTextFieldNombre);
        formularioEspectaculo.add(jLabelFechaHora);
        formularioEspectaculo.add(jFormattedFechaHora);
        formularioEspectaculo.add(new JLabel("Estadio:"));
        formularioEspectaculo.add(jComboBoxEstadios);

        //Layout general
        setLayout(new BorderLayout(20, 20));
        add(formularioEspectaculo, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        if (idEspectaculo == 0) { //Acción de botón MODIFICAR
            btnGrabar.setText("Crear");
            btnGrabar.addActionListener(e -> {
                Espectaculo espectaculo = new Espectaculo();
                espectaculo.setNombre(jTextFieldNombre.getText());
                espectaculo.setEstadio((Estadio) jComboBoxEstadios.getSelectedItem());

                try {
                    String textoFechaHora = jFormattedFechaHora.getText();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                    LocalDateTime fechaHora = LocalDateTime.parse(textoFechaHora, formatter);
                    espectaculo.setFechaHora(fechaHora);

                    serviceEspectaculo.insertar(espectaculo);
                    JOptionPane.showMessageDialog(null, "Espectáculo guardado con éxito");
                    panel.mostrar(2);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            });
        } else { //Acción de botón MODIFICAR
            try {
                Espectaculo espectaculoActual = serviceEspectaculo.consultar(idEspectaculo);

                jTextFieldNombre.setText(espectaculoActual.getNombre());
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                jFormattedFechaHora.setText(espectaculoActual.getFechaHora().format(formatter));

                //Selecciono el estadio actual en el combo
                for (int i = 0; i < jComboBoxEstadios.getItemCount(); i++) {
                    Estadio estadio = jComboBoxEstadios.getItemAt(i);
                    if (estadio.getIdEstadio() == espectaculoActual.getEstadio().getIdEstadio()) {
                        jComboBoxEstadios.setSelectedIndex(i);
                        break;
                    }
                }

                btnGrabar.setText("Modificar"); //Únicamente cambio el nombre del botón
                btnGrabar.addActionListener(e -> {
                    espectaculoActual.setNombre(jTextFieldNombre.getText());
                    espectaculoActual.setEstadio((Estadio) jComboBoxEstadios.getSelectedItem());

                    try {
                        String textoFechaHora = jFormattedFechaHora.getText();
                        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                        LocalDateTime fechaHora = LocalDateTime.parse(textoFechaHora, formatter2);
                        espectaculoActual.setFechaHora(fechaHora);

                        serviceEspectaculo.modificar(espectaculoActual);
                        JOptionPane.showMessageDialog(null, "Espectáculo modificado con éxito");
                        panel.mostrar(2);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                    }
                });

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al cargar espectáculo: " + e.getMessage());
            }
        }

        //Acción de botón VOLVER
        btnVolver.addActionListener(e -> panel.mostrar(2));
    }
}

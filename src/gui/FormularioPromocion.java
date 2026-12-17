package gui;

import entidades.Promocion;
import service.ServicePromocion;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class FormularioPromocion extends JPanel {

    //ATRIBUTOS
    private ServicePromocion servicePromocion;
    private PanelManager panel;
    private JPanel formularioPromocion;

    private JLabel jLabelDescripcion, jLabelHoraInicio, jLabelHoraFin, jLabelPorcentajeDescuento;
    private JTextField jTextFieldDescripcion, jTextFieldPorcentajeDescuento;
    private JFormattedTextField jFormattedHoraInicio, jFormattedHoraFin ;
    private JButton btnGrabar, btnVolver;

    //CONSTRUCTOR
    public FormularioPromocion(PanelManager panel, int idPromocion) {
        this.panel = panel;
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        armarFormulario(idPromocion);
    }

    //MÉTODOS
    //Armar formulario
    public void armarFormulario(int idPromocion) {
        servicePromocion = new ServicePromocion();

        formularioPromocion = new JPanel(new GridLayout(4, 2, 10, 10));
        jLabelDescripcion = new JLabel("Descripción:");
        jTextFieldDescripcion = new JTextField(20);
        jLabelHoraInicio = new JLabel("Hora inicio (HH:mm):");
        try {
            MaskFormatter formatter = new MaskFormatter("##:##");
            formatter.setPlaceholderCharacter('_');
            jFormattedHoraInicio = new JFormattedTextField(formatter);
        } catch (Exception e) {
            jFormattedHoraInicio = new JFormattedTextField();
        }
        jLabelHoraFin = new JLabel("Hora fin (HH:mm):");
        try {
            MaskFormatter formatter = new MaskFormatter("##:##");
            formatter.setPlaceholderCharacter('_');
            jFormattedHoraFin = new JFormattedTextField(formatter);
        } catch (Exception e) {
            jFormattedHoraFin = new JFormattedTextField();
        }
        jLabelPorcentajeDescuento = new JLabel("Porcentaje de descuento:");
        jTextFieldPorcentajeDescuento = new JTextField(20);

        //Panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        btnGrabar = new JButton();
        btnVolver = new JButton("Volver");
        panelBotones.add(btnGrabar);
        panelBotones.add(btnVolver);

        formularioPromocion.add(jLabelDescripcion);
        formularioPromocion.add(jTextFieldDescripcion);
        formularioPromocion.add(jLabelHoraInicio);
        formularioPromocion.add(jFormattedHoraInicio);
        formularioPromocion.add(jLabelHoraFin);
        formularioPromocion.add(jFormattedHoraFin);
        formularioPromocion.add(jLabelPorcentajeDescuento);
        formularioPromocion.add(jTextFieldPorcentajeDescuento);

        //Layout general
        setLayout(new BorderLayout(20, 20));
        add(formularioPromocion, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        //Acción del botón GRABAR
        if (idPromocion == 0) {
            btnGrabar.setText("Crear");
            btnGrabar.addActionListener(e -> {
                Promocion promocion = new Promocion();
                promocion.setDescripcion(jTextFieldDescripcion.getText());
                promocion.setPorcentajeDescuento(Double.parseDouble(jTextFieldPorcentajeDescuento.getText()));
                try {
                    String textoHoraInicio = jFormattedHoraInicio.getText();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
                    LocalTime horaInicio = LocalTime.parse(textoHoraInicio, formatter);
                    promocion.setHoraInicio(LocalTime.from(horaInicio));

                    String textoHoraFin = jFormattedHoraFin.getText();
                    LocalTime horaFin = LocalTime.parse(textoHoraFin, formatter);
                    promocion.setHoraFin(LocalTime.from(horaFin));

                    servicePromocion.insertar(promocion);
                    JOptionPane.showMessageDialog(null, "Promoción guardada con éxito");
                    panel.mostrar(13);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            });
        } else { //Acción del botón MODIFICAR
            try {
                Promocion promocionActual = servicePromocion.consultar(idPromocion);

                jTextFieldDescripcion.setText(promocionActual.getDescripcion());
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
                jFormattedHoraInicio.setText(promocionActual.getHoraInicio().format(formatter));
                jFormattedHoraFin.setText(promocionActual.getHoraFin().format(formatter));
                jTextFieldPorcentajeDescuento.setText(Double.toString(promocionActual.getPorcentajeDescuento()));

                btnGrabar.setText("Modificar");
                btnGrabar.addActionListener(e -> {
                    promocionActual.setDescripcion(jTextFieldDescripcion.getText());
                    promocionActual.setPorcentajeDescuento(Double.parseDouble(jTextFieldPorcentajeDescuento.getText()));

                    try {
                        String textoHoraInicio = jFormattedHoraInicio.getText();
                        DateTimeFormatter formatter3 = DateTimeFormatter.ofPattern("HH:mm");
                        LocalTime horaInicio = LocalTime.parse(textoHoraInicio, formatter3);
                        promocionActual.setHoraInicio(LocalTime.from(horaInicio));

                        String textoHoraFin = jFormattedHoraFin.getText();
                        LocalTime horaFin = LocalTime.parse(textoHoraFin, formatter);
                        promocionActual.setHoraFin(LocalTime.from(horaFin));

                        servicePromocion.modificar(promocionActual);
                        JOptionPane.showMessageDialog(null, "Promoción modificada con éxito");
                        panel.mostrar(13);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                    }
                });

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al cargar promociones: " + e.getMessage());
            }
        }

        //Acción del botón VOLVER
        btnVolver.addActionListener(e -> panel.mostrar(13));
    }
}
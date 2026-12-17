package gui;

import entidades.Usuario;
import service.ServiceUsuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FormularioUsuario extends JPanel{

    //ATRIBUTOS
    private ServiceUsuario serviceUsuario;
    private PanelManager panel;
    private JPanel formularioUsuario;

    private JLabel jLabelNombre, jLabelEmail, jLabelUsername, jLabelPassword, jLabelRol;
    private JTextField jTextFieldNombre, jTextFieldEmail, jTextFieldUsername;
    private JPasswordField jPasswordField;
    private JComboBox<String> jComboBoxRol;

    private JButton btnGrabar, btnVolver;

    //CONSTRUCTOR
    public FormularioUsuario(PanelManager panel, int idUsuario) {
        this.panel = panel;
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        armarFormulario(idUsuario);
    }

    //MÉTODOS
    //Armar formulario
    public void armarFormulario(int idUsuario) {
        serviceUsuario = new ServiceUsuario();

        formularioUsuario = new JPanel(new GridLayout(5, 1, 10, 10));
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        jLabelNombre = new JLabel("Nombre y Apellido:");
        jTextFieldNombre = new JTextField(20);
        jLabelEmail = new JLabel("Email:");
        jTextFieldEmail = new JTextField(20);
        jLabelUsername = new JLabel("Username:");
        jTextFieldUsername = new JTextField(20);
        jLabelPassword = new JLabel("Password:");
        jPasswordField = new JPasswordField(20);
        jLabelRol= new JLabel("Rol:");
        jComboBoxRol = new JComboBox<>();
        jComboBoxRol.addItem("Seleccione un rol...");
        jComboBoxRol.addItem("ADMINISTRADOR");
        jComboBoxRol.addItem("VENDEDOR");
        jComboBoxRol.setSelectedIndex(0);

        formularioUsuario.add(jLabelNombre);
        formularioUsuario.add(jTextFieldNombre);
        formularioUsuario.add(jLabelEmail);
        formularioUsuario.add(jTextFieldEmail);
        formularioUsuario.add(jLabelUsername);
        formularioUsuario.add(jTextFieldUsername);
        formularioUsuario.add(jLabelPassword);
        formularioUsuario.add(jPasswordField);
        formularioUsuario.add(jLabelRol);
        formularioUsuario.add(jComboBoxRol);

        //Panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        btnGrabar = new JButton();
        btnVolver = new JButton("Volver");
        panelBotones.add(btnGrabar);
        panelBotones.add(btnVolver);

        //Layout general
        setLayout(new BorderLayout(20, 20));
        add(formularioUsuario, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        if (idUsuario == 0) { //Acción de botón CREAR
            btnGrabar.setText("Crear");
            btnGrabar.addActionListener(e -> {
                Usuario usuario = new Usuario();

                usuario.setNombre(jTextFieldNombre.getText());
                usuario.setEmail(jTextFieldEmail.getText());
                usuario.setUsername(jTextFieldUsername.getText());
                usuario.setPassword(new String(jPasswordField.getPassword()));
                usuario.setRol((String) jComboBoxRol.getSelectedItem());

                if (usuario.getNombre().isEmpty() || usuario.getEmail().isEmpty()
                        || usuario.getUsername().isEmpty() || usuario.getPassword().isEmpty()
                        || usuario.getRol().equals("Seleccione un rol...")) {
                    JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios.");
                    return;
                }

                try {
                    serviceUsuario.insertar(usuario);
                    JOptionPane.showMessageDialog(null, "Usuario creado con éxito");
                    panel.mostrar(8);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error al crear usuario: " + ex.getMessage());
                }
            });

        } else { //Acción de botón MODIFICAR
            try {
                Usuario usuarioExistente = serviceUsuario.consultar(idUsuario);

                jTextFieldNombre.setText(usuarioExistente.getNombre());
                jTextFieldEmail.setText(usuarioExistente.getEmail());
                jTextFieldUsername.setText(usuarioExistente.getUsername());
                jPasswordField.setText(usuarioExistente.getPassword());
                jComboBoxRol.setSelectedItem(usuarioExistente.getRol());

                btnGrabar.setText("Modificar");
                btnGrabar.addActionListener(e -> {
                    usuarioExistente.setNombre(jTextFieldNombre.getText());
                    usuarioExistente.setEmail(jTextFieldEmail.getText());
                    usuarioExistente.setUsername(jTextFieldUsername.getText());
                    usuarioExistente.setPassword(new String(jPasswordField.getPassword()));
                    usuarioExistente.setRol((String) jComboBoxRol.getSelectedItem());

                    if (usuarioExistente.getNombre().isEmpty() || usuarioExistente.getEmail().isEmpty()
                            || usuarioExistente.getUsername().isEmpty() || usuarioExistente.getPassword().isEmpty()
                            || usuarioExistente.getRol().equals("Seleccione un rol...")) {
                        JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios.");
                        return;
                    }

                    try {
                        serviceUsuario.modificar(usuarioExistente);
                        JOptionPane.showMessageDialog(null, "Usuario modificado con éxito");
                        panel.mostrar(8); // Volver al reporte de usuarios
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error al modificar usuario: " + ex.getMessage());
                    }
                });

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error al cargar el usuario: " + ex.getMessage());
            }
        }


        //Acción de botón VOLVER
        btnVolver.addActionListener(e -> panel.mostrar(8, idUsuario));
    }

}

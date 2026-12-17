package gui;

import entidades.Usuario;
import service.ServiceException;
import service.ServiceUsuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginPanel extends JPanel {

    //ATRIBUTOS
    private ServiceUsuario serviceUsuario;
    private PanelManager panelManager;

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton btnLogin;

    //CONSTRUCTOR
    public LoginPanel(PanelManager panelManager) {
        this.panelManager = panelManager;
        this.serviceUsuario = new ServiceUsuario();
        armarFormulario();
    }

    //MÉTODOS
    public void armarFormulario() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(30, 60, 30, 60));

        JLabel titulo = new JLabel("Sistema de Entradas", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        add(titulo, BorderLayout.NORTH);
        titulo.setBorder(new EmptyBorder(0, 0, 20, 0));

        // Panel formulario
        JPanel loginPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        loginPanel.add(new JLabel("Nombre de usuario:"));
        usernameField = new JTextField();
        loginPanel.add(usernameField);

        loginPanel.add(new JLabel("Contraseña:"));
        passwordField = new JPasswordField();
        loginPanel.add(passwordField);

        loginPanel.add(new JLabel()); //espacio vacío

        btnLogin = new JButton("Ingresar");
        loginPanel.add(btnLogin);

        add(loginPanel, BorderLayout.CENTER);

        //Acción boton LOGIN
        btnLogin.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            try {
                Usuario usuario = serviceUsuario.login(username, password);
                JOptionPane.showMessageDialog(this, "¡Bienvenid@ " + usuario.getNombre() + "!");
                panelManager.setUsuarioLogueado(usuario);
                panelManager.mostrar(1);

            } catch (ServiceException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Login fallido", JOptionPane.ERROR_MESSAGE);
                usernameField.setText("");
                passwordField.setText("");
            }
        });
    }
}



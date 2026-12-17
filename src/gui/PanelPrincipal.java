package gui;

import entidades.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class PanelPrincipal extends JPanel {

    //ATRIBUTOS
    private PanelManager panelManager;
    private Usuario usuario;

    //CONSTRUCTOR
    public PanelPrincipal(PanelManager panelManager, Usuario usuario) {
        this.panelManager = panelManager;
        this.usuario = usuario;
        armarPanel();
    }

    //MÉTODOS
    public void armarPanel() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(30, 40, 30, 40));

        JLabel titulo = new JLabel("Menú Principal", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setBorder(new EmptyBorder(0, 0, 15, 0));

        JLabel infoUsuario = new JLabel("Usuario: " + usuario.getNombre() + " | Rol: " + usuario.getRol(), SwingConstants.CENTER);
        infoUsuario.setFont(new Font("Arial", Font.PLAIN, 14));
        infoUsuario.setBorder(new EmptyBorder(0, 0, 30, 0));

        //Panel de botones
        JPanel botonesPanel = new JPanel(new GridLayout(0, 1, 10, 10));

        //Agrego botones según el rol
        String rol = usuario.getRol().toUpperCase();

        if (rol.equals("ADMINISTRADOR")) {
            JButton btnEspectaculo = new JButton("Administrar Espectáculos");
            JButton btnEstadio = new JButton("Administrar Estadios y Ubicaciones");
            JButton btnUsuario = new JButton("Administrar Usuarios");
            JButton btnPromocion = new JButton("Administrar Promociones");
            JButton btnReporte = new JButton("Ver Reporte de Ventas");

            botonesPanel.add(btnEspectaculo);
            botonesPanel.add(btnEstadio);
            botonesPanel.add(btnUsuario);
            botonesPanel.add(btnPromocion);
            botonesPanel.add(btnReporte);

            //Acciones de los botones
            btnEspectaculo.addActionListener(e -> {
                panelManager.mostrar(2);
            });

            btnEstadio.addActionListener(e -> {
                panelManager.mostrar(4);
            });

            btnUsuario.addActionListener(e -> {
                panelManager.mostrar(8);
            });

            btnPromocion.addActionListener(e -> {
                panelManager.mostrar(13);
            });

            btnReporte.addActionListener(e -> {
                panelManager.mostrar(12);
            });

        } else if (rol.equals("VENDEDOR")) {
            JButton btnRegistrarVenta = new JButton("Mis ventas");
            botonesPanel.add(btnRegistrarVenta);

            btnRegistrarVenta.addActionListener(e -> {
                panelManager.mostrar(10);
            });
        }

        JButton btnSalir = new JButton("Cerrar sesión");
        btnSalir.addActionListener(e -> {
            int confirmacion = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea cerrar la sesión?", "Cerrar sesión", JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                panelManager.mostrar(0);
            }
        });
        botonesPanel.add(btnSalir);

        add(titulo, BorderLayout.NORTH);
        add(infoUsuario, BorderLayout.CENTER);
        add(botonesPanel, BorderLayout.SOUTH);
    }
}


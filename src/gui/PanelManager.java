package gui;

import entidades.Usuario;

import javax.swing.*;
import java.awt.*;

public class PanelManager {

    //ATRIBUTOS
    private JFrame jFrame;
    private Usuario usuarioLogueado;
    private int estadioSeleccionadoId = 0;

    //CONSTRUCTOR
    public PanelManager() {
        jFrame = new JFrame("Sistema de Entradas");
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setLayout(new BorderLayout());

        mostrarFormulario(0, 0); //Pantalla de login siempre al inicio
    }

    //MÉTODOS
    //Mostrar JPanel
    public void mostrar(JPanel panel) {
        jFrame.getContentPane().removeAll();
        jFrame.getContentPane().add(BorderLayout.CENTER, panel);
        jFrame.validate();
        jFrame.repaint();
        jFrame.pack();
        jFrame.setLocationRelativeTo(null);
        jFrame.setVisible(true);
    }

    //Mostrar por código de pantalla
    //Cuando se quiere CREAR (no se pasa id)
    public void mostrar(int codigoPantalla) {
        mostrarFormulario(codigoPantalla, 0);
    }

    //Cuando se quiere MODIFICAR (se pasa id del seleccionado)
    public void mostrar(int codigoPantalla, int idEntidad) {
        mostrarFormulario(codigoPantalla, idEntidad);
    }

    //Cambia la pantalla según el código
    private void mostrarFormulario(int codigoPantalla, int idEntidad) {
        JPanel panelAMostrar;

        switch (codigoPantalla) {
            case 0:
                panelAMostrar = new LoginPanel(this);
                break;
            case 1:
                panelAMostrar = new PanelPrincipal(this, usuarioLogueado);
                break;
            case 2:
                panelAMostrar = new ReporteEspectaculo(this);
                break;
            case 3:
                panelAMostrar = new FormularioEspectaculo(this, idEntidad);
                break;
            case 4:
                panelAMostrar = new ReporteEstadio(this);
                break;
            case 5:
                panelAMostrar = new FormularioEstadio(this, idEntidad);
                break;
            case 6:
                panelAMostrar = new FormularioUbicacion(this, 0, estadioSeleccionadoId);
                break;
            case 7:
                panelAMostrar = new FormularioUbicacion(this, idEntidad, estadioSeleccionadoId);
                break;
            case 8:
                panelAMostrar = new ReporteUsuario(this);
                break;
            case 9:
                panelAMostrar = new FormularioUsuario(this,idEntidad);
                break;
            case 10:
                panelAMostrar = new ReporteVenta(this,usuarioLogueado);
                break;
            case 11:
                panelAMostrar = new FormularioVenta(this, idEntidad, usuarioLogueado);
                break;
            case 12:
                panelAMostrar = new ReporteVentaAdministrador(this);
                break;
            case 13:
                panelAMostrar = new ReportePromocion(this);
                break;
            case 14:
                panelAMostrar = new FormularioPromocion(this, idEntidad);
                break;
            default:
                System.out.println("Pantalla no definida");
                return;
        }
        mostrar(panelAMostrar);
    }

    //GETTERS Y SETTERS
    public void setUsuarioLogueado(Usuario usuario) {
        this.usuarioLogueado = usuario;
    }

    public void setEstadioSeleccionadoId(int id) {
        this.estadioSeleccionadoId = id;
    }
}

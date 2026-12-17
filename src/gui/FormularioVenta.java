package gui;

import entidades.*;
import service.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class FormularioVenta extends JPanel {

    // ATRIBUTOS
    private ServiceVenta serviceVenta;
    private ServicePromocion servicePromocion = new ServicePromocion();
    private PanelManager panel;
    private Usuario usuarioLogueado;
    private JPanel formularioVenta;

    private JLabel jLabelNombreCliente, jLabelCantidadEntradas, jLabelEspectaculo, jLabelUbicacion, jLabelPrecioTotal, jLabelDescuentoPromo, jLabelDescuentoAbono, jLabelPrecioFinal;
    private JTextField jTextFieldNombreCliente, jTextFieldCantidadEntradas, jTextFieldPrecioTotal;
    private JComboBox<Espectaculo> jComboBoxEspectaculos;
    private JComboBox<Ubicacion> jComboBoxUbicaciones;
    private JComboBox<String> jComboBoxAbono;
    private JButton btnGrabar, btnVolver;

    //CONSTRUCTOR
    public FormularioVenta(PanelManager panel, int idVenta, Usuario usuarioLogueado) {
        this.panel = panel;
        this.usuarioLogueado = usuarioLogueado;
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        try {
            armarFormulario(idVenta);
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(null, "Error al armar formulario de venta: " + e.getMessage());
        }
    }

    //MÉTODOS
    //Armar formulario
    public void armarFormulario(int idVenta) throws ServiceException {
        serviceVenta = new ServiceVenta();

        //Panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        btnGrabar = new JButton();
        btnVolver = new JButton("Volver");
        panelBotones.add(btnGrabar);
        panelBotones.add(btnVolver);

        formularioVenta = new JPanel(new GridLayout(8, 2, 10, 10)); // ahora tiene 3 filas
        jLabelNombreCliente = new JLabel("Nombre cliente:");
        jTextFieldNombreCliente = new JTextField(20);
        jLabelEspectaculo = new JLabel("Espectáculo:");

        //ComboBox de espectáculos
        jComboBoxEspectaculos = new JComboBox<>();
        try {
            List<Espectaculo> espectaculos = new ServiceEspectaculo().consultarTodos();

            Espectaculo opcionPorDefecto = new Espectaculo();
            opcionPorDefecto.setIdEspectaculo(0);
            opcionPorDefecto.setNombre("Seleccione un espectáculo...");
            jComboBoxEspectaculos.addItem(opcionPorDefecto);

            if (espectaculos.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay espectáculos disponibles. Por favor, crea un espectáculo antes.");
                btnGrabar.setEnabled(false);
            } else {
                for (Espectaculo e : espectaculos) {
                    jComboBoxEspectaculos.addItem(e);
                }
                btnGrabar.setEnabled(true);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar espectáculos: " + e.getMessage());
        }
        jLabelUbicacion = new JLabel("Ubicación:");

        //Combo box de ubicaciones
        jComboBoxUbicaciones = new JComboBox<>();
        jComboBoxUbicaciones.addActionListener(e -> calcularYMostrarPrecioTotal());
        jComboBoxEspectaculos.addActionListener(e -> {
            try {
                jComboBoxUbicaciones.removeAllItems();
                List<Ubicacion> ubicaciones = new ServiceUbicacion().consultarPorEstadio(((Espectaculo)jComboBoxEspectaculos.getSelectedItem()).getEstadio().getIdEstadio());
                Ubicacion opcionPorDefecto = new Ubicacion();
                opcionPorDefecto.setIdUbicacion(0);
                opcionPorDefecto.setNombre("Seleccione una ubicación...");
                jComboBoxUbicaciones.addItem(opcionPorDefecto);
                if (ubicaciones.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No hay ubicaciones disponibles. Por favor, crea una ubicación antes.");
                    btnGrabar.setEnabled(false);
                } else {
                    for (Ubicacion u : ubicaciones) {
                        jComboBoxUbicaciones.addItem(u);
                    }
                    btnGrabar.setEnabled(true);
                }
                calcularYMostrarPrecioTotal();
            } catch (Exception u) {
                JOptionPane.showMessageDialog(null, "Error al cargar ubicaciones: " + u.getMessage());
            }
        });
        jLabelCantidadEntradas = new JLabel("Cantidad de entradas:");
        jTextFieldCantidadEntradas = new JTextField(20);
        jTextFieldCantidadEntradas.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() { //Todo esto es para que se vaya actualizando el precio según lo que se ingresa
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                calcularYMostrarPrecioTotal();
            }
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                calcularYMostrarPrecioTotal();
            }
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                calcularYMostrarPrecioTotal();
            }
        });

        jLabelPrecioTotal = new JLabel("Precio total:");
        jTextFieldPrecioTotal = new JTextField(20);
        jTextFieldPrecioTotal.setEditable(false);
        jTextFieldPrecioTotal.setBackground(Color.LIGHT_GRAY);

        jLabelDescuentoAbono = new JLabel("Abono:");
        String[] opcionesAbono = {"Sin abono", "Abono Parcial (50%)", "Abono Total (100%)"};
        jComboBoxAbono = new JComboBox<>(opcionesAbono);
        jComboBoxAbono.addActionListener(e -> calcularYMostrarPrecioTotal()); //Para que se vaya actualizando a medida que cambia la selección

        jLabelDescuentoPromo = new JLabel("Descuento promo: 0%");
        jLabelDescuentoAbono = new JLabel("Descuento abono: 0%");
        jLabelPrecioTotal = new JLabel("Precio base: $0.00");
        jLabelPrecioFinal = new JLabel("Precio final: $0.00");

        formularioVenta.add(jLabelNombreCliente);
        formularioVenta.add(jTextFieldNombreCliente);
        formularioVenta.add(jLabelEspectaculo);
        formularioVenta.add(jComboBoxEspectaculos);
        formularioVenta.add(jLabelUbicacion);
        formularioVenta.add(jComboBoxUbicaciones);
        formularioVenta.add(jLabelCantidadEntradas);
        formularioVenta.add(jTextFieldCantidadEntradas);
        formularioVenta.add(new JLabel("Abono:"));
        formularioVenta.add(jComboBoxAbono);
        formularioVenta.add(jLabelDescuentoPromo);
        formularioVenta.add(jLabelDescuentoAbono);
        formularioVenta.add(jLabelPrecioTotal);
        formularioVenta.add(jLabelPrecioFinal);

        //Layout general
        setLayout(new BorderLayout(20, 20));
        add(formularioVenta, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        //Acción de botón CREAR
        if (idVenta == 0) {
            btnGrabar.setText("Crear");
            btnGrabar.addActionListener(e -> {

                if (jTextFieldNombreCliente.getText().trim().isEmpty()
                        || jTextFieldCantidadEntradas.getText().trim().isEmpty()
                        || jComboBoxEspectaculos.getSelectedIndex() == 0
                        || jComboBoxUbicaciones.getSelectedIndex() == 0) {
                    JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios.");
                    return;
                }

                Venta venta = new Venta();
                venta.setUsuario(usuarioLogueado);
                venta.setClienteNombre(jTextFieldNombreCliente.getText());
                venta.setEspectaculo((Espectaculo) jComboBoxEspectaculos.getSelectedItem());
                venta.setUbicacion((Ubicacion) jComboBoxUbicaciones.getSelectedItem());
                venta.setCantidadEntradas(Integer.parseInt(jTextFieldCantidadEntradas.getText()));
                venta.setEstadio(((Espectaculo) jComboBoxEspectaculos.getSelectedItem()).getEstadio());
                venta.setFecha(LocalDateTime.now());

                int cantidad = venta.getCantidadEntradas();
                double precioBase = cantidad * venta.getUbicacion().getPrecio(); //obtengo el precio base

                double descuentoPromo = 0;
                Promocion promocionActiva = null;
                try {
                    promocionActiva = servicePromocion.buscarPromocionActiva(LocalTime.now()); //busco promociones según la hora de ahora
                } catch (ServiceException ex) {
                    throw new RuntimeException(ex);
                }
                if (promocionActiva != null) {
                    descuentoPromo = promocionActiva.getPorcentajeDescuento();
                }

                //busco el descuento abono depende el tipo
                double descuentoAbono = 0;
                String abonoSeleccionado = (String) jComboBoxAbono.getSelectedItem();
                if (abonoSeleccionado.equals("Abono Parcial (50%)")) {
                    descuentoAbono = 50;
                } else if (abonoSeleccionado.equals("Abono Total (100%)")) {
                    descuentoAbono = 100;
                }

                //aplico los descuentos
                double precioConPromo = precioBase * (1 - descuentoPromo); //no divido por 100 porque ya está en porcentaje
                double precioFinal = precioConPromo * (1 - descuentoAbono / 100);

                venta.setPrecioTotal(precioFinal); //seteo el precio final recién ahora

                try {
                    //VALIDACIÓN DE CAPACIDAD POR ESTADIO
                    Espectaculo espectaculoSeleccionado = (Espectaculo) jComboBoxEspectaculos.getSelectedItem();
                    int idEstadio = espectaculoSeleccionado.getEstadio().getIdEstadio();
                    int capacidadEstadio = espectaculoSeleccionado.getEstadio().getCapacidad();
                    int yaVendidasEstadio = serviceVenta.obtenerEntradasVendidasPorEstadio(idEstadio);
                    int cantidadDeseada = Integer.parseInt(jTextFieldCantidadEntradas.getText());
                    int disponibles = capacidadEstadio - yaVendidasEstadio;

                    if (yaVendidasEstadio + cantidadDeseada > capacidadEstadio) {
                        JOptionPane.showMessageDialog(null,
                                "No se pueden vender " + cantidadDeseada + " entradas para el espectáculo \"" + espectaculoSeleccionado.getNombre() + "\".\n" +
                                        "Capacidad total del estadio: " + capacidadEstadio + "\n" +
                                        "Entradas ya vendidas: " + yaVendidasEstadio + "\n" +
                                        "Entradas disponibles: " + disponibles);
                        return; //salgo sin grabar
                    }

                    //VALIDACIÓN DE CAPACIDAD POR UBICACIÓN
                    Ubicacion ubicacionSeleccionada = (Ubicacion) jComboBoxUbicaciones.getSelectedItem();
                    int yaVendidas = serviceVenta.obtenerCantidadVendidaPorUbicacion(ubicacionSeleccionada.getIdUbicacion());
                    int disponiblesUbicacion = ubicacionSeleccionada.getCapacidad()-yaVendidas;

                    if (yaVendidas + cantidadDeseada > ubicacionSeleccionada.getCapacidad()) {
                        JOptionPane.showMessageDialog(null,
                                "No se pueden vender " + cantidadDeseada + " entradas para la ubicación \"" + ubicacionSeleccionada.getNombre() + "\".\n" +
                                        "Capacidad de la ubicación: " + ubicacionSeleccionada.getCapacidad() + "\n" +
                                        "Entradas ya vendidas en esta ubicación: " + yaVendidas + "\n" +
                                        "Entradas disponibles en esta ubicación: " + disponiblesUbicacion);
                        return; //salgo sin guardar
                    }

                    serviceVenta.insertar(venta);
                    JOptionPane.showMessageDialog(null, "Venta guardado con éxito");
                    panel.mostrar(10);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            });
        } else { //Acción de botón MODIFICAR
            try {
                Venta ventaActual = serviceVenta.consultar(idVenta);

                jTextFieldNombreCliente.setText(ventaActual.getClienteNombre());
                //Selecciono el espectáculo actual en el combo
                for (int i = 0; i < jComboBoxEspectaculos.getItemCount(); i++) {
                    Espectaculo espectaculo = jComboBoxEspectaculos.getItemAt(i);
                    if (espectaculo.getIdEspectaculo() == ventaActual.getEspectaculo().getIdEspectaculo()) {
                        jComboBoxEspectaculos.setSelectedIndex(i);
                        break;
                    }
                }
                //Selecciono la ubicación actual en el combo
                for (int i = 0; i < jComboBoxUbicaciones.getItemCount(); i++) {
                    Ubicacion ubicacion = jComboBoxUbicaciones.getItemAt(i);
                    if (ubicacion.getIdUbicacion() == ventaActual.getUbicacion().getIdUbicacion()) {
                        jComboBoxUbicaciones.setSelectedIndex(i);
                        break;
                    }
                }
                jTextFieldCantidadEntradas.setText(Integer.toString(ventaActual.getCantidadEntradas()));
                jTextFieldPrecioTotal.setText(Double.toString(ventaActual.getPrecioTotal()));


                btnGrabar.setText("Modificar");
                btnGrabar.addActionListener(e -> {
                    ventaActual.setClienteNombre(jTextFieldNombreCliente.getText());
                    ventaActual.setEspectaculo((Espectaculo) jComboBoxEspectaculos.getSelectedItem());
                    ventaActual.setUbicacion((Ubicacion) jComboBoxUbicaciones.getSelectedItem());
                    ventaActual.setCantidadEntradas(Integer.parseInt(jTextFieldCantidadEntradas.getText()));
                    ventaActual.setEstadio(((Espectaculo) jComboBoxEspectaculos.getSelectedItem()).getEstadio());
                    ventaActual.setFecha(LocalDateTime.now());

                    //Calculo precio final igual que en el botón crear...
                    int cantidad = ventaActual.getCantidadEntradas();
                    double precioBase = cantidad * ventaActual.getUbicacion().getPrecio();

                    double descuentoPromo = 0;
                    Promocion promocionActiva = null;
                    try {
                        promocionActiva = servicePromocion.buscarPromocionActiva(LocalTime.now());
                    } catch (ServiceException ex) {
                        throw new RuntimeException(ex);
                    }
                    if (promocionActiva != null) {
                        descuentoPromo = promocionActiva.getPorcentajeDescuento();
                    }

                    double descuentoAbono = 0;
                    String abonoSeleccionado = (String) jComboBoxAbono.getSelectedItem();
                    if (abonoSeleccionado.equals("Abono Parcial (50%)")) {
                        descuentoAbono = 50;
                    } else if (abonoSeleccionado.equals("Abono Total (100%)")) {
                        descuentoAbono = 100;
                    }

                    double precioConPromo = precioBase * (1 - descuentoPromo);
                    double precioFinal = precioConPromo * (1 - descuentoAbono / 100);

                    ventaActual.setPrecioTotal(precioFinal);

                    try {
                        //VALIDACIÓN DE CAPACIDAD POR ESTADIO
                        Espectaculo espectaculoSeleccionado = (Espectaculo) jComboBoxEspectaculos.getSelectedItem();
                        int idEstadio = espectaculoSeleccionado.getEstadio().getIdEstadio();
                        int capacidadEstadio = espectaculoSeleccionado.getEstadio().getCapacidad();
                        int yaVendidasEstadio = serviceVenta.obtenerEntradasVendidasPorEstadio(idEstadio);
                        int cantidadDeseada = Integer.parseInt(jTextFieldCantidadEntradas.getText());

                        System.out.println("ID Estadio: " + idEstadio);
                        System.out.println("Capacidad Estadio: " + capacidadEstadio);

                        if (yaVendidasEstadio + cantidadDeseada > capacidadEstadio) {
                            JOptionPane.showMessageDialog(null,
                                    "No se pueden vender " + cantidadDeseada + " entradas para el espectáculo "
                                            + espectaculoSeleccionado.getNombre() + ".\nCapacidad total del estadio: " + capacidadEstadio
                                            + "\nEntradas ya vendidas: " + yaVendidasEstadio
                                            + "\nDisponibles: " + (capacidadEstadio - yaVendidasEstadio));
                            return; //salgo sin grabar
                        }

                        //VALIDACIÓN DE CAPACIDAD POR UBICACIÓN
                        Ubicacion ubicacionSeleccionada = (Ubicacion) jComboBoxUbicaciones.getSelectedItem();

                        int yaVendidas = serviceVenta.obtenerCantidadVendidaPorUbicacion(ubicacionSeleccionada.getIdUbicacion());

                        if (yaVendidas + cantidadDeseada > ubicacionSeleccionada.getCapacidad()) {
                            JOptionPane.showMessageDialog(null,
                                    "No se pueden vender " + cantidadDeseada + " entradas.\n" +
                                            "Disponibles en esta ubicación: " + (ubicacionSeleccionada.getCapacidad() - yaVendidas));
                            return; //salgo sin guardar
                        }

                        serviceVenta.modificar(ventaActual);
                        JOptionPane.showMessageDialog(null, "Venta modificada con éxito");
                        panel.mostrar(10);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                    }
                });

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al cargar venta: " + e.getMessage());
            }
        }

        //Acción de botón VOLVER
        btnVolver.addActionListener(e -> panel.mostrar(10));
    }

    //Calcular y mostrar precio total
    private void calcularYMostrarPrecioTotal() {
        try {
            int cantidad = Integer.parseInt(jTextFieldCantidadEntradas.getText().trim());
            Ubicacion ubicacion = (Ubicacion) jComboBoxUbicaciones.getSelectedItem();
            if (ubicacion != null && ubicacion.getIdUbicacion() != 0 && cantidad > 0) {
                double precioBase = cantidad * ubicacion.getPrecio();

                //busco promoción activa según hora actual
                double descuentoPromo = 0;
                Promocion promocionActiva = servicePromocion.buscarPromocionActiva(LocalTime.now());
                if (promocionActiva != null) {
                    descuentoPromo = promocionActiva.getPorcentajeDescuento();
                }

                //descuento por abono
                String abonoSeleccionado = (String) jComboBoxAbono.getSelectedItem();
                double descuentoAbono = 0;
                if (abonoSeleccionado.equals("Abono Parcial (50%)")) {
                    descuentoAbono = 50;
                } else if (abonoSeleccionado.equals("Abono Total (100%)")) {
                    descuentoAbono = 100;
                }

                //actualizo las etiquetas descuento
                jLabelDescuentoPromo.setText(String.format("Descuento promo: %.0f%%", descuentoPromo*100));
                jLabelDescuentoAbono.setText(String.format("Descuento abono: %.0f%%", descuentoAbono));
                jLabelPrecioTotal.setText(String.format("Precio base: $ %.2f", precioBase));

                //calculo precio final
                double precioConPromo = precioBase * (1 - descuentoPromo);
                double precioFinal = precioConPromo * (1 - descuentoAbono / 100);

                jLabelPrecioFinal.setText(String.format("Precio final: $ %.2f", precioFinal));

            } else {
                jLabelPrecioTotal.setText("Precio base: $0.00");
                jLabelPrecioFinal.setText("Precio final: $0.00");
                jLabelDescuentoPromo.setText("Descuento promo: 0%");
                jLabelDescuentoAbono.setText("Descuento abono: 0%");
            }
        } catch (NumberFormatException | ServiceException e) {
            jLabelPrecioTotal.setText("Precio base: $0.00");
            jLabelPrecioFinal.setText("Precio final: $0.00");
            jLabelDescuentoPromo.setText("Descuento promo: 0%");
            jLabelDescuentoAbono.setText("Descuento abono: 0%");
        }
    }

}

package Vista;
import java.awt.*;
import javax.swing.*;

public class PrincipalView extends JFrame {

    // Componentes de la compra
    public JTextField txtNombre;
    public JTextField txtApellido;
    public JTextField txtCedula;

    public JComboBox<String> cmbEvento;
    public JSpinner spCantidad;

    public JRadioButton rbDebito;
    public JRadioButton rbCredito;

    public JButton btnRegistrar;
    public JButton btnComprar;

    // Componentes de eventos
    public JButton btnAnterior;
    public JButton btnSiguiente;

    public JLabel lblImagen;
    public JLabel lblEvento;

    // Información de compras
    public JTextArea areaCompra;

    public JTabbedPane pestañas;

    public int posicion = 0;

    public String[] eventos = {
        "Concierto de Rock - 20/12/2026",
        "Festival de Salsa - 27/12/2026",
        "Noche de Reggaeton - 10/01/2027"
    };

    public String[] imagenes = {
        "/imagenes/concierto1.jpg",
        "/imagenes/concierto2.jpg",
        "/imagenes/concierto3.jpg"
    };

    public PrincipalView() {

        setTitle("CALIVENTAS - Sistema de Conciertos");
        setSize(850, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        // COLORES
        Color azul = new Color(0, 35, 80);
        Color amarillo = new Color(255, 193, 7);
        Color gris = new Color(245, 245, 245);

        // ENCABEZADO
        JPanel encabezado = new JPanel();
        encabezado.setBounds(0, 0, 850, 95);
        encabezado.setBackground(azul);
        encabezado.setLayout(null);
        add(encabezado);

     // LOGO CALIVENTAS

JLabel lblLogo = new JLabel();

java.net.URL rutaLogo =
        getClass().getResource("/imagenes/logo.jpg");

if (rutaLogo != null) {

    ImageIcon icono = new ImageIcon(rutaLogo);

    Image imagenLogo = icono.getImage().getScaledInstance(
            180, 75, Image.SCALE_SMOOTH
    );

    lblLogo.setIcon(new ImageIcon(imagenLogo));

} else {

    lblLogo.setText("CALIVENTAS");
    lblLogo.setForeground(Color.YELLOW);

    System.out.println("NO SE ENCONTRO EL LOGO");
}

lblLogo.setBounds(20, 8, 200, 80);
encabezado.add(lblLogo);

        // PESTAÑAS
        pestañas = new JTabbedPane();
        pestañas.setBounds(20, 105, 795, 490);
        pestañas.setFont(new Font("Arial", Font.BOLD, 14));
        add(pestañas);

        // =================================
        // PESTAÑA 1: EVENTOS
        // =================================

        JPanel panelEventos = new JPanel();
        panelEventos.setLayout(null);
        panelEventos.setBackground(gris);

        lblEvento = new JLabel("", SwingConstants.CENTER);
        lblEvento.setBounds(80, 20, 620, 35);
        lblEvento.setFont(new Font("Arial", Font.BOLD, 21));
        lblEvento.setForeground(azul);
        panelEventos.add(lblEvento);

        lblImagen = new JLabel("", SwingConstants.CENTER);
        lblImagen.setBounds(160, 70, 450, 250);
        lblImagen.setBorder(
                BorderFactory.createLineBorder(azul, 2)
        );
        panelEventos.add(lblImagen);

        btnAnterior = new JButton("Anterior");
        btnAnterior.setBounds(180, 350, 150, 45);
        btnAnterior.setBackground(azul);
        btnAnterior.setForeground(Color.WHITE);
        panelEventos.add(btnAnterior);

        btnSiguiente = new JButton("Siguiente");
        btnSiguiente.setBounds(450, 350, 150, 45);
        btnSiguiente.setBackground(amarillo);
        btnSiguiente.setForeground(Color.BLACK);
        panelEventos.add(btnSiguiente);

        pestañas.addTab("Eventos", panelEventos);

        // =================================
        // PESTAÑA 2: COMPRAR BOLETAS
        // =================================

        JPanel panelCompra = new JPanel();
        panelCompra.setLayout(null);
        panelCompra.setBackground(gris);

        JLabel lblNombre = new JLabel("Primer nombre:");
        lblNombre.setBounds(25, 20, 150, 25);
        panelCompra.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(25, 45, 260, 30);
        panelCompra.add(txtNombre);

        JLabel lblApellido = new JLabel("Primer apellido:");
        lblApellido.setBounds(25, 85, 150, 25);
        panelCompra.add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setBounds(25, 110, 260, 30);
        panelCompra.add(txtApellido);

        JLabel lblCedula = new JLabel("Cédula:");
        lblCedula.setBounds(25, 150, 150, 25);
        panelCompra.add(lblCedula);

        txtCedula = new JTextField();
        txtCedula.setBounds(25, 175, 260, 30);
        panelCompra.add(txtCedula);

        JLabel lblSeleccion = new JLabel("Seleccionar concierto:");
        lblSeleccion.setBounds(25, 215, 180, 25);
        panelCompra.add(lblSeleccion);

        cmbEvento = new JComboBox<>(eventos);
        cmbEvento.setBounds(25, 240, 310, 30);
        panelCompra.add(cmbEvento);

        JLabel lblCantidad = new JLabel("Cantidad de boletas:");
        lblCantidad.setBounds(25, 280, 180, 25);
        panelCompra.add(lblCantidad);

        spCantidad = new JSpinner(
                new SpinnerNumberModel(1, 1, 3, 1)
        );

        spCantidad.setBounds(25, 305, 100, 30);
        panelCompra.add(spCantidad);

        btnRegistrar = new JButton("Registrar datos");
        btnRegistrar.setBounds(25, 350, 260, 40);
        btnRegistrar.setBackground(amarillo);
        panelCompra.add(btnRegistrar);

        // MÉTODOS DE PAGO

        JLabel lblPago = new JLabel("Método de pago:");
        lblPago.setBounds(370, 20, 180, 25);
        panelCompra.add(lblPago);

        rbDebito = new JRadioButton("Tarjeta débito");
        rbDebito.setBounds(370, 50, 180, 30);
        rbDebito.setBackground(gris);
        rbDebito.setEnabled(false);
        panelCompra.add(rbDebito);

        rbCredito = new JRadioButton("Tarjeta crédito");
        rbCredito.setBounds(370, 85, 180, 30);
        rbCredito.setBackground(gris);
        rbCredito.setEnabled(false);
        panelCompra.add(rbCredito);

        ButtonGroup grupoPago = new ButtonGroup();
        grupoPago.add(rbDebito);
        grupoPago.add(rbCredito);

        btnComprar = new JButton("Confirmar compra");
        btnComprar.setBounds(370, 130, 200, 40);
        btnComprar.setBackground(azul);
        btnComprar.setForeground(Color.WHITE);
        btnComprar.setEnabled(false);
        panelCompra.add(btnComprar);

        // ÁREA DE INFORMACIÓN

        JLabel lblInformacion = new JLabel("Información de compras:");
        lblInformacion.setBounds(370, 200, 250, 25);
        panelCompra.add(lblInformacion);

        areaCompra = new JTextArea();
        areaCompra.setEditable(false);
        areaCompra.setFont(new Font("Arial", Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(areaCompra);
        scroll.setBounds(370, 230, 370, 160);
        panelCompra.add(scroll);

        pestañas.addTab("Comprar Boletas", panelCompra);

        // =================================
        // PESTAÑA 3: CERRAR SESIÓN
        // =================================

        JPanel panelCerrar = new JPanel();
        panelCerrar.setLayout(null);
        panelCerrar.setBackground(gris);

        JLabel lblMensaje = new JLabel(
                "¿Desea cerrar la sesión?",
                SwingConstants.CENTER
        );

        lblMensaje.setBounds(150, 120, 480, 50);
        lblMensaje.setFont(new Font("Arial", Font.BOLD, 25));
        lblMensaje.setForeground(azul);
        panelCerrar.add(lblMensaje);

        JButton btnCerrarSesion = new JButton("Cerrar sesión");
        btnCerrarSesion.setBounds(280, 210, 220, 55);
        btnCerrarSesion.setBackground(amarillo);
        btnCerrarSesion.setFont(
                new Font("Arial", Font.BOLD, 18)
        );
        panelCerrar.add(btnCerrarSesion);

        btnCerrarSesion.addActionListener(e -> {

            LoginView login = new LoginView();

            new Controlador.LoginController(login);

            login.setVisible(true);

            dispose();
        });

        pestañas.addTab("Cerrar Sesión", panelCerrar);

        // CARGAR PRIMER EVENTO
        cargarEvento();

    }

    // =================================
    // MÉTODO PARA MOSTRAR LOS EVENTOS
    // =================================

    public void cargarEvento() {

        lblEvento.setText(eventos[posicion]);

        java.net.URL ruta =
                getClass().getResource(imagenes[posicion]);

        if (ruta != null) {

            ImageIcon imagen = new ImageIcon(ruta);

            Image foto = imagen.getImage()
                    .getScaledInstance(450, 250, Image.SCALE_SMOOTH);

            lblImagen.setIcon(new ImageIcon(foto));
            lblImagen.setText("");

        } else {

            lblImagen.setIcon(null);
            lblImagen.setText(
                    "No se encontró la imagen del concierto"
            );

            System.out.println(
                    "No se encontró: " + imagenes[posicion]
            );
        }
    }
}

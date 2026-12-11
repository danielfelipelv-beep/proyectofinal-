package Vista;
import java.awt.*;
import javax.swing.*;
public class LoginView extends JFrame {
    public JTextField txtUsuario;
    public JPasswordField txtClave;
    public JButton btnIngresar;
    public LoginView() {
        Color azul = new Color(0, 95, 135);
        Color amarillo = new Color(255, 193, 7);

        setTitle("Caliventas - Inicio de sesión");
        setSize(400, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JPanel encabezado = new JPanel();
        encabezado.setBounds(0, 0, 400, 65);
        encabezado.setBackground(azul);
        encabezado.setLayout(null);
        add(encabezado);

        JLabel titulo = new JLabel("CALIVENTAS", SwingConstants.CENTER);
        titulo.setBounds(50, 15, 300, 35);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 23));
        titulo.setForeground(amarillo);
        encabezado.add(titulo);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(65, 100, 100, 25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(65, 125, 260, 30);
        add(txtUsuario);

        JLabel lblClave = new JLabel("Contraseña:");
        lblClave.setBounds(65, 165, 100, 25);
        add(lblClave);

        txtClave = new JPasswordField();
        txtClave.setBounds(65, 190, 260, 30);
        add(txtClave);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(125, 240, 150, 35);
        btnIngresar.setBackground(amarillo);
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(btnIngresar);
    }
}

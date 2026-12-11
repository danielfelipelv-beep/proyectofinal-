package Controlador;
import Vista.LoginView;
import Vista.PrincipalView;
import javax.swing.*;
import java.awt.event.*;

public class LoginController {

    private LoginView vista;

    public LoginController(LoginView vista) {

        this.vista = vista;

        vista.btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ingresar();
            }
        });
    }

    public void ingresar() {

        String usuario = vista.txtUsuario.getText();
        String clave = new String(vista.txtClave.getPassword());

        if (usuario.equals("operario")
                && clave.equals("caliventas")) {

            JOptionPane.showMessageDialog(vista,
                    "Bienvenido a Caliventas");

            PrincipalView principal = new PrincipalView();

            new VentaController(principal);

            principal.setVisible(true);
            vista.dispose();

        } else {

            JOptionPane.showMessageDialog(vista,
                    "Usuario o contraseña incorrectos");
        }
    }
}

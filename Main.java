package Vista;
import Controlador.LoginController;

public class Main {

    public static void main(String[] args) {

        LoginView login = new LoginView();

        new LoginController(login);

        login.setVisible(true);
    }
}

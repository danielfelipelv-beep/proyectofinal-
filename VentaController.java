
package Controlador;

import Vista.PrincipalView;
import Modelo.Cliente;
import javax.swing.*;
import java.util.ArrayList;

public class VentaController {

    private PrincipalView vista;
    private ArrayList<Cliente> compras;

    public VentaController(PrincipalView vista) {

        this.vista = vista;
        compras = new ArrayList<>();

        vista.btnAnterior.addActionListener(e -> anterior());

        vista.btnSiguiente.addActionListener(e -> siguiente());

        vista.btnRegistrar.addActionListener(e -> registrar());

        vista.btnComprar.addActionListener(e -> comprar());
    }

    // CAMBIAR AL EVENTO ANTERIOR

    public void anterior() {

        vista.posicion--;

        if (vista.posicion < 0) {
            vista.posicion = vista.eventos.length - 1;
        }

        vista.cargarEvento();
    }

    // CAMBIAR AL SIGUIENTE EVENTO

    public void siguiente() {

        vista.posicion++;

        if (vista.posicion >= vista.eventos.length) {
            vista.posicion = 0;
        }

        vista.cargarEvento();
    }

    // REGISTRAR LOS DATOS DEL CLIENTE

    public void registrar() {

        String nombre = vista.txtNombre.getText();
        String apellido = vista.txtApellido.getText();
        String cedula = vista.txtCedula.getText();

        int cantidad = (int) vista.spCantidad.getValue();

        if (nombre.isEmpty() || apellido.isEmpty()
                || cedula.isEmpty()) {

            JOptionPane.showMessageDialog(vista,
                    "Complete todos los datos");

            return;
        }

        // CONTAR LAS BOLETAS COMPRADAS POR LA CÉDULA

        int total = 0;

        for (int i = 0; i < compras.size(); i++) {

            if (compras.get(i).getCedula().equals(cedula)) {

                total = total + compras.get(i).getCantidad();
            }
        }

        if (total + cantidad > 3) {

            JOptionPane.showMessageDialog(vista,
                    "Solo puede comprar 3 boletas por cédula");

            return;
        }

        vista.rbDebito.setEnabled(true);
        vista.rbCredito.setEnabled(true);

        vista.btnComprar.setEnabled(true);

        JOptionPane.showMessageDialog(vista,
                "Datos registrados. Seleccione el método de pago");
    }

    // CONFIRMAR LA COMPRA

    public void comprar() {

        String nombre = vista.txtNombre.getText();
        String apellido = vista.txtApellido.getText();
        String cedula = vista.txtCedula.getText();

        String evento = (String) vista.cmbEvento.getSelectedItem();

        int cantidad = (int) vista.spCantidad.getValue();

        String pago = "";

        if (vista.rbDebito.isSelected()) {
            pago = "Tarjeta débito";
        }

        if (vista.rbCredito.isSelected()) {
            pago = "Tarjeta crédito";
        }

        if (pago.isEmpty()) {

            JOptionPane.showMessageDialog(vista,
                    "Seleccione un método de pago");

            return;
        }

        Cliente cliente = new Cliente(
                nombre, apellido, cedula,
                evento, cantidad, pago);

        compras.add(cliente);

        // MOSTRAR LA INFORMACIÓN DE LA COMPRA

        vista.areaCompra.append(
                "CLIENTE: " + cliente.getNombre() + " "
                + cliente.getApellido() + "\n"
                + "CÉDULA: " + cliente.getCedula() + "\n"
                + "EVENTO: " + cliente.getEvento() + "\n"
                + "BOLETAS: " + cliente.getCantidad() + "\n"
                + "PAGO: " + cliente.getPago() + "\n"
                + "-----------------------------\n"
        );

        JOptionPane.showMessageDialog(vista,
                "Compra realizada correctamente");

        // LIMPIAR EL FORMULARIO

        vista.txtNombre.setText("");
        vista.txtApellido.setText("");
        vista.txtCedula.setText("");

        vista.spCantidad.setValue(1);

        vista.rbDebito.setSelected(false);
        vista.rbCredito.setSelected(false);

        vista.rbDebito.setEnabled(false);
        vista.rbCredito.setEnabled(false);

        vista.btnComprar.setEnabled(false);
    }
}

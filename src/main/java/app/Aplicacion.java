package app;

import model.*;
import javax.swing.JOptionPane;
import java.time.LocalTime;
import java.util.ArrayList;

public class Aplicacion {
    public static void main(String[] args) {

        Empresa empresa = new Empresa("Uniquindio");

        empresa.agregarEmpleado(new Empleado("Juan", "123", LocalTime.of(8, 30), LocalTime.of(17, 0)));
        empresa.agregarEmpleado(new Empleado("Maria", "456", LocalTime.of(7, 50), LocalTime.of(17, 0)));
        empresa.agregarEmpleado(new Empleado("Pedro", "789", LocalTime.of(9, 10), LocalTime.of(17, 0)));

        int opcion = 0;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "MENU\n" +
                            "1. Consultar empleados que llegaron tarde\n" +
                            "2. Salir"
            ));

            switch (opcion) {

                case 1:

                    String horaTexto = JOptionPane.showInputDialog("Ingrese hora de entrada empresa (HH:mm)");

                    LocalTime horaEntradaEmpresa = LocalTime.parse(horaTexto);

                    ArrayList<Empleado> lista = empresa.consultaEmpleadosTarde(horaEntradaEmpresa);

                    String mensaje = "EMPLEADOS QUE LLEGARON TARDE\n\n";

                    for (int i = 0; i < lista.size(); i++) {
                        mensaje += lista.get(i).toString();
                    }

                    JOptionPane.showMessageDialog(null, mensaje);
                    break;

                case 2:
                    JOptionPane.showMessageDialog(null, "Saliendo...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
            }

        } while (opcion != 2);
    }
}
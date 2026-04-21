package model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Empresa {

    private String nombre;
    private List<Empleado> listaEmpleados;

    public Empresa(String nombre) {
        this.nombre = nombre;
        this.listaEmpleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        listaEmpleados.add(empleado);
    }

    public ArrayList<Empleado> consultaEmpleadosTarde(LocalTime horaEntradaEmpresa) {

        ArrayList<Empleado> resultado = new ArrayList<>();

        for (int i = 0; i < listaEmpleados.size(); i++) {

            Empleado empleadoAux = listaEmpleados.get(i);

            if (empleadoAux.llegoTarde(horaEntradaEmpresa)) {
                resultado.add(empleadoAux);
            }
        }
        return resultado;
    }
}
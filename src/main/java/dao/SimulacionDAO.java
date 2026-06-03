package dao;

import java.util.ArrayList;
import java.util.List;

import modelo.Simulacion;

public class SimulacionDAO {

    private static final List<Simulacion> simulaciones = new ArrayList<>();

    public void agregar(Simulacion simulacion) {
        simulaciones.add(simulacion);
    }

    public List<Simulacion> listar() {
        return simulaciones;
    }

    public void eliminar(int index) {
        if (index >= 0 && index < simulaciones.size()) {
            simulaciones.remove(index);
        }
    }

    public void limpiar() {
        simulaciones.clear();
    }

    public int totalSimulaciones() {
        return simulaciones.size();
    }
}

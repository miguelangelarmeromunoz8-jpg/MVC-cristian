package modelo;

import controlador.Coordinador;
import modelo.conexion.ConexionBD;

public class LogicaReinicio {

    @SuppressWarnings("unused")
	private Coordinador coordinador;

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    public void limpiarTodo() {
        ConexionBD.historialVentas.clear();
    }
}
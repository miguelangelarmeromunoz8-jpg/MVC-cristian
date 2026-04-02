package modelo;

import controlador.Coordinador;

public class MotorDescuentos {

    @SuppressWarnings("unused")
	private Coordinador coordinador;

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    public double obtenerPorcentaje(String tipo) {
        if (tipo.equals("A")) {
            return 40;
        }
        if (tipo.equals("B")) {
            return 20;
        }
        if (tipo.equals("C")) {
            return 10;
        }
        return 0;
    }
}
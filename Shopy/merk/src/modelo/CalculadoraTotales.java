package modelo;

import controlador.Coordinador;

public class CalculadoraTotales {

    @SuppressWarnings("unused")
	private Coordinador coordinador;

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    public double calcularDescuento(double precio,
                                     int cantidad,
                                     double porcentaje) {
        double subtotal   = precio * cantidad;
        double descuento  = subtotal * porcentaje / 100;
        return descuento;
    }

    public double calcularTotal(double precio,
                                 int cantidad,
                                 double descuento) {
        double subtotal = precio * cantidad;
        double total    = subtotal - descuento;
        return total;
    }
}
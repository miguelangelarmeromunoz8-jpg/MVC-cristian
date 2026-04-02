package modelo.dao;

import controlador.Coordinador;

public class UsuarioDAO {

    @SuppressWarnings("unused")
	private Coordinador coordinador;

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    public String obtenerDescripcion(String tipo) {
        if (tipo.equals("A")) {
            return "Afiliado Oro - 40% de descuento";
        }
        if (tipo.equals("B")) {
            return "Afiliado Plata - 20% de descuento";
        }
        if (tipo.equals("C")) {
            return "Afiliado Bronce - 10% de descuento";
        }
        return "Tipo desconocido";
    }
}
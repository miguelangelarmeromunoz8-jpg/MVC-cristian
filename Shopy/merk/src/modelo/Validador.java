package modelo;

import controlador.Coordinador;

public class Validador {

    @SuppressWarnings("unused")
	private Coordinador coordinador;

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    public boolean validarTexto(String valor) {
        if (valor == null) {
            return false;
        }
        if (valor.trim().equals("")) {
            return false;
        }
        try {
            Double.parseDouble(valor.trim());
            return false;
        } catch (Exception e) {
            return true;
        }
    }

    public boolean validarNumero(String valor) {
        if (valor == null) {
            return false;
        }
        if (valor.trim().equals("")) {
            return false;
        }
        try {
            int numero = Integer.parseInt(valor.trim());
            if (numero > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            return false;
        }
    }

    public boolean validarCamposCliente(String nombre,
                                         String telefono,
                                         String tipo) {
        boolean nombreOk   = validarTexto(nombre);
        boolean telefonoOk = !telefono.trim().equals("");
        boolean tipoOk     = tipo.equals("A")
                          || tipo.equals("B")
                          || tipo.equals("C");

        if (nombreOk == true && telefonoOk == true && tipoOk == true) {
            return true;
        } else {
            return false;
        }
    }
}
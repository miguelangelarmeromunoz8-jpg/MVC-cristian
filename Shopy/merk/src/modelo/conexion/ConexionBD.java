package modelo.conexion;

import java.util.ArrayList;
import controlador.Coordinador;
import modelo.dto.VentaDTO;

@SuppressWarnings("unused")
public class ConexionBD {

    @SuppressWarnings("rawtypes")
	public static ArrayList historialVentas = new ArrayList();

    private Coordinador coordinador;

    public ConexionBD() {
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }
}
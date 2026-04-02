package modelo.dao;

import java.util.ArrayList;
import controlador.Coordinador;
import modelo.conexion.ConexionBD;
import modelo.dto.VentaDTO;

public class VentaDAO {

    @SuppressWarnings("unused")
	private Coordinador coordinador;

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    public void guardar(VentaDTO venta) {
        ConexionBD.historialVentas.add(venta);
    }

    public ArrayList listar() {
        ArrayList copia = new ArrayList();
        for (int i = 0; i < ConexionBD.historialVentas.size(); i++) {
            copia.add(ConexionBD.historialVentas.get(i));
        }
        return copia;
    }

    public void limpiar() {
        ConexionBD.historialVentas.clear();
    }
}
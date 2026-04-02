package modelo;

import controlador.Coordinador;
import modelo.dto.VentaDTO;

public class FormateadorHTML {

    @SuppressWarnings("unused")
	private Coordinador coordinador;

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    public String generarFactura(VentaDTO venta) {
        String html = "<html><body style='font-family:Arial;padding:10px'>";
        html = html + "<h2 style='color:#333;text-align:center'>TEGNO</h2>";
        html = html + "<h3 style='color:#555;text-align:center'>Comprobante de Venta</h3>";
        html = html + "<hr/>";
        html = html + "<p><b>Cliente:</b> "  + venta.getCliente().getNombre()   + "</p>";
        html = html + "<p><b>Telefono:</b> " + venta.getCliente().getTelefono() + "</p>";
        html = html + "<p><b>Afiliacion:</b> Tipo "
                    + venta.getCliente().getTipoAfiliacion() + "</p>";
        html = html + "<hr/>";
        html = html + "<p><b>Producto:</b> "  + venta.getProducto().getNombre()  + "</p>";
        html = html + "<p><b>Marca:</b> "     + venta.getProducto().getMarca()   + "</p>";
        html = html + "<p><b>Modelo:</b> "    + venta.getProducto().getModelo()  + "</p>";
        html = html + "<p><b>Voltaje:</b> "   + venta.getProducto().getVoltaje() + "</p>";
        html = html + "<p><b>Cantidad:</b> "  + venta.getCantidad()              + "</p>";
        html = html + "<hr/>";
        html = html + "<p><b>Precio unitario:</b> $"
                    + (int) venta.getProducto().getPrecio() + "</p>";
        html = html + "<p><b>Descuento ("
                    + (int) venta.getPorcentajeDescuento()
                    + "%):</b> <span style='color:green'>- $"
                    + (int) venta.getDescuentoAplicado() + "</span></p>";
        html = html + "<p style='font-size:16px'><b>TOTAL A PAGAR: $"
                    + (int) venta.getTotalFinal() + "</b></p>";
        html = html + "<hr/>";
        html = html + "<p style='color:#888;text-align:center'>"
                    + "Gracias por su compra - TEGNO</p>";
        html = html + "</body></html>";
        return html;
    }
}
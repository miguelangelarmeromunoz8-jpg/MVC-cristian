package controlador;

import java.util.ArrayList;
import modelo.MotorDescuentos;
import modelo.CalculadoraTotales;
import modelo.Validador;
import modelo.FormateadorHTML;
import modelo.LogicaReinicio;
import modelo.conexion.ConexionBD;
import modelo.dao.VentaDAO;
import modelo.dao.UsuarioDAO;
import modelo.dto.ClienteDTO;
import modelo.dto.ProductoDTO;
import modelo.dto.VentaDTO;
import vista.VentanaPrincipal;
import vista.VentanaRegistro;
import vista.VentanaCompra;
import vista.VentanaResultado;
import vista.VentanaHistorial;

public class Coordinador {

    private VentanaPrincipal  ventanaPrincipal;
    private VentanaRegistro   ventanaRegistro;
    private VentanaCompra     ventanaCompra;
    private VentanaResultado  ventanaResultado;
    private VentanaHistorial  ventanaHistorial;

    private MotorDescuentos    motorDescuentos;
    private CalculadoraTotales calculadoraTotales;
    private Validador          validador;
    private FormateadorHTML    formateadorHTML;
    private LogicaReinicio     logicaReinicio;
    private VentaDAO           ventaDAO;
    private UsuarioDAO         usuarioDAO;
    private ConexionBD         conexionBD;

    public void setVentanaPrincipal(VentanaPrincipal v) {
        ventanaPrincipal = v;
    }
    public void setVentanaRegistro(VentanaRegistro v) {
        ventanaRegistro = v;
    }
    public void setVentanaCompra(VentanaCompra v) {
        ventanaCompra = v;
    }
    public void setVentanaResultado(VentanaResultado v) {
        ventanaResultado = v;
    }
    public void setVentanaHistorial(VentanaHistorial v) {
        ventanaHistorial = v;
    }

    public void setMotorDescuentos(MotorDescuentos m) {
        motorDescuentos = m;
    }
    public void setCalculadoraTotales(CalculadoraTotales c) {
        calculadoraTotales = c;
    }
    public void setValidador(Validador v) {
        validador = v;
    }
    public void setFormateadorHTML(FormateadorHTML f) {
        formateadorHTML = f;
    }
    public void setLogicaReinicio(LogicaReinicio l) {
        logicaReinicio = l;
    }
    public void setVentaDAO(VentaDAO d) {
        ventaDAO = d;
    }
    public void setUsuarioDAO(UsuarioDAO d) {
        usuarioDAO = d;
    }
    public void setConexionBD(ConexionBD c) {
        conexionBD = c;
    }

    public void mostrarVentanaPrincipal() {
        ventanaPrincipal.setVisible(true);
    }

    public void mostrarVentanaRegistro() {
        ventanaRegistro.limpiarFormulario();
        ventanaRegistro.setVisible(true);
    }

    public void mostrarVentanaCompra(ClienteDTO cliente) {
        ventanaCompra.cargarCliente(cliente);
        ventanaCompra.setVisible(true);
    }

    public void mostrarVentanaResultado(VentaDTO venta) {
        ventanaResultado.mostrarFactura(venta);
        ventanaResultado.setVisible(true);
    }

    public void mostrarVentanaHistorial() {
        ventanaHistorial.cargarHistorial();
        ventanaHistorial.setVisible(true);
    }

    public boolean validarTexto(String valor) {
        return validador.validarTexto(valor);
    }

    public boolean validarNumero(String valor) {
        return validador.validarNumero(valor);
    }

    public boolean validarCliente(String nombre,
                                   String telefono,
                                   String tipo) {
        return validador.validarCamposCliente(nombre, telefono, tipo);
    }

    public double obtenerPorcentaje(String tipo) {
        return motorDescuentos.obtenerPorcentaje(tipo);
    }

    public double calcularDescuento(String tipo,
                                     double precio,
                                     int cantidad) {
        double porcentaje = motorDescuentos.obtenerPorcentaje(tipo);
        return calculadoraTotales.calcularDescuento(precio, cantidad, porcentaje);
    }

    public double calcularTotal(double precio,
                                 int cantidad,
                                 double descuento) {
        return calculadoraTotales.calcularTotal(precio, cantidad, descuento);
    }

    public String generarHTMLFactura(VentaDTO venta) {
        return formateadorHTML.generarFactura(venta);
    }

    public VentaDTO procesarCompra(ClienteDTO cliente,
                                    ProductoDTO producto,
                                    int cantidad) {
        double porcentaje = motorDescuentos.obtenerPorcentaje(
                cliente.getTipoAfiliacion());

        double descuento = calculadoraTotales.calcularDescuento(
                producto.getPrecio(), cantidad, porcentaje);

        double total = calculadoraTotales.calcularTotal(
                producto.getPrecio(), cantidad, descuento);

        VentaDTO venta = new VentaDTO();
        venta.setCliente(cliente);
        venta.setProducto(producto);
        venta.setCantidad(cantidad);
        venta.setPorcentajeDescuento(porcentaje);
        venta.setDescuentoAplicado(descuento);
        venta.setTotalFinal(total);

        ventaDAO.guardar(venta);

        return venta;
    }

    public ArrayList obtenerHistorial() {
        return ventaDAO.listar();
    }

    public void reiniciarSistema() {
        logicaReinicio.limpiarTodo();
        ventanaRegistro.limpiarFormulario();
        ventanaCompra.limpiarFormulario();
    }
}
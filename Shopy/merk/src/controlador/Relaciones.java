package controlador;

import modelo.MotorDescuentos;
import modelo.CalculadoraTotales;
import modelo.Validador;
import modelo.FormateadorHTML;
import modelo.LogicaReinicio;
import modelo.conexion.ConexionBD;
import modelo.dao.VentaDAO;
import modelo.dao.UsuarioDAO;
import vista.VentanaPrincipal;
import vista.VentanaRegistro;
import vista.VentanaCompra;
import vista.VentanaResultado;
import vista.VentanaHistorial;

public class Relaciones {

    public Relaciones() {

        VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
        VentanaRegistro  ventanaRegistro  = new VentanaRegistro(ventanaPrincipal, true);
        VentanaCompra    ventanaCompra    = new VentanaCompra(ventanaPrincipal, true);
        VentanaResultado ventanaResultado = new VentanaResultado(ventanaPrincipal, true);
        VentanaHistorial ventanaHistorial = new VentanaHistorial(ventanaPrincipal, true);

        MotorDescuentos    motorDescuentos    = new MotorDescuentos();
        CalculadoraTotales calculadoraTotales = new CalculadoraTotales();
        Validador          validador          = new Validador();
        FormateadorHTML    formateadorHTML    = new FormateadorHTML();
        LogicaReinicio     logicaReinicio     = new LogicaReinicio();
        VentaDAO           ventaDAO           = new VentaDAO();
        UsuarioDAO         usuarioDAO         = new UsuarioDAO();
        ConexionBD         conexionBD         = new ConexionBD();
        Coordinador        coordinador        = new Coordinador();

        ventanaPrincipal.setCoordinador(coordinador);
        ventanaRegistro.setCoordinador(coordinador);
        ventanaCompra.setCoordinador(coordinador);
        ventanaResultado.setCoordinador(coordinador);
        ventanaHistorial.setCoordinador(coordinador);

        motorDescuentos.setCoordinador(coordinador);
        calculadoraTotales.setCoordinador(coordinador);
        validador.setCoordinador(coordinador);
        formateadorHTML.setCoordinador(coordinador);
        logicaReinicio.setCoordinador(coordinador);
        ventaDAO.setCoordinador(coordinador);
        usuarioDAO.setCoordinador(coordinador);
        conexionBD.setCoordinador(coordinador);

        coordinador.setVentanaPrincipal(ventanaPrincipal);
        coordinador.setVentanaRegistro(ventanaRegistro);
        coordinador.setVentanaCompra(ventanaCompra);
        coordinador.setVentanaResultado(ventanaResultado);
        coordinador.setVentanaHistorial(ventanaHistorial);
        coordinador.setMotorDescuentos(motorDescuentos);
        coordinador.setCalculadoraTotales(calculadoraTotales);
        coordinador.setValidador(validador);
        coordinador.setFormateadorHTML(formateadorHTML);
        coordinador.setLogicaReinicio(logicaReinicio);
        coordinador.setVentaDAO(ventaDAO);
        coordinador.setUsuarioDAO(usuarioDAO);
        coordinador.setConexionBD(conexionBD);

        coordinador.mostrarVentanaPrincipal();
    }
}
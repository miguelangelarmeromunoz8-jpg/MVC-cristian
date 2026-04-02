package vista;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import controlador.Coordinador;
import modelo.dto.ClienteDTO;
import modelo.dto.ProductoDTO;
import modelo.dto.VentaDTO;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

@SuppressWarnings("serial")
public class VentanaCompra extends JDialog implements ActionListener {

    private Coordinador coordinador;
    private ClienteDTO  clienteActual;
    private JComboBox   cmbProducto;
    private JTextField  txtCantidad;
    private JLabel      lblPrecioBase;
    private JLabel      lblDescuento;
    private JLabel      lblTotal;
    private JLabel      lblMensaje;
    private JButton     btnCalcular;
    private JButton     btnComprar;
    private JButton     btnCancelar;

    private String[] nombresProductos = {
        "Nevera Samsung",
        "Lavadora LG",
        "Televisor Sony",
        "Microondas Haceb",
        "Licuadora Oster"
    };
    private double[] preciosProductos = {
        1800000,
        1200000,
        2500000,
         450000,
         180000
    };
    private String[] marcasProductos = {
        "Samsung", "LG", "Sony", "Haceb", "Oster"
    };
    private String[] modelosProductos = {
        "NV200", "LW500", "TV55", "MC300", "LC100"
    };
    private String[] voltajesProductos = {
        "110V", "110V", "110V", "110V", "110V"
    };

    public VentanaCompra(VentanaPrincipal parent, boolean modal) {
        super(parent, modal);
        setTitle("Seleccion de Producto");
        setSize(480, 380);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        JLabel lblTitulo = new JLabel("PANEL DE PRODUCTOS");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 10, 480, 30);
        getContentPane().add(lblTitulo);

        JLabel lblProducto = new JLabel("Producto:");
        lblProducto.setFont(new Font("Arial", Font.BOLD, 13));
        lblProducto.setBounds(30, 55, 90, 25);
        getContentPane().add(lblProducto);

        String[] opcionesCombo = new String[nombresProductos.length];
        for (int i = 0; i < nombresProductos.length; i++) {
            opcionesCombo[i] = nombresProductos[i]
                    + "  -  $" + (int) preciosProductos[i];
        }
        cmbProducto = new JComboBox(opcionesCombo);
        cmbProducto.setBounds(130, 55, 320, 25);
        getContentPane().add(cmbProducto);

        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setFont(new Font("Arial", Font.BOLD, 13));
        lblCantidad.setBounds(30, 95, 90, 25);
        getContentPane().add(lblCantidad);

        txtCantidad = new JTextField("1");
        txtCantidad.setBounds(130, 95, 80, 25);
        getContentPane().add(txtCantidad);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(230, 95, 100, 25);
        btnCalcular.addActionListener(this);
        getContentPane().add(btnCalcular);

        JSeparator sep = new JSeparator();
        sep.setBounds(30, 135, 420, 2);
        getContentPane().add(sep);

        JLabel lblNombrePrecio = new JLabel("Precio base:");
        lblNombrePrecio.setFont(new Font("Arial", Font.BOLD, 13));
        lblNombrePrecio.setBounds(30, 150, 150, 25);
        getContentPane().add(lblNombrePrecio);

        lblPrecioBase = new JLabel("---");
        lblPrecioBase.setBounds(200, 150, 250, 25);
        getContentPane().add(lblPrecioBase);

        JLabel lblNombreDesc = new JLabel("Descuento:");
        lblNombreDesc.setFont(new Font("Arial", Font.BOLD, 13));
        lblNombreDesc.setBounds(30, 185, 150, 25);
        getContentPane().add(lblNombreDesc);

        lblDescuento = new JLabel("---");
        lblDescuento.setForeground(new Color(0, 128, 0));
        lblDescuento.setBounds(200, 185, 250, 25);
        getContentPane().add(lblDescuento);

        JLabel lblNombreTotal = new JLabel("TOTAL:");
        lblNombreTotal.setFont(new Font("Arial", Font.BOLD, 14));
        lblNombreTotal.setBounds(30, 220, 150, 25);
        getContentPane().add(lblNombreTotal);

        lblTotal = new JLabel("---");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setBounds(200, 220, 250, 25);
        getContentPane().add(lblTotal);

        btnComprar = new JButton("Realizar Compra");
        btnComprar.setBounds(50, 280, 180, 38);
        btnComprar.addActionListener(this);
        getContentPane().add(btnComprar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(250, 280, 180, 38);
        btnCancelar.addActionListener(this);
        getContentPane().add(btnCancelar);

        lblMensaje = new JLabel("");
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        lblMensaje.setBounds(20, 328, 440, 22);
        getContentPane().add(lblMensaje);
    }

    public void cargarCliente(ClienteDTO cliente) {
        clienteActual = cliente;
        setTitle("Compra - Cliente: " + cliente.getNombre()
                + "  (Tipo " + cliente.getTipoAfiliacion() + ")");
        lblPrecioBase.setText("---");
        lblDescuento.setText("---");
        lblTotal.setText("---");
        lblMensaje.setText("");
        txtCantidad.setText("1");
    }

    public void limpiarFormulario() {
        txtCantidad.setText("1");
        lblPrecioBase.setText("---");
        lblDescuento.setText("---");
        lblTotal.setText("---");
        lblMensaje.setText("");
        clienteActual = null;
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    private void calcular() {
        boolean cantidadOk = coordinador.validarNumero(txtCantidad.getText());
        if (cantidadOk == false) {
            lblMensaje.setText("La cantidad debe ser un numero mayor a 0.");
            lblMensaje.setForeground(Color.RED);
            txtCantidad.setBackground(new Color(255, 200, 200));
            return;
        }

        txtCantidad.setBackground(Color.WHITE);
        lblMensaje.setText("");

        int indice    = cmbProducto.getSelectedIndex();
        double precio = preciosProductos[indice];
        int cantidad  = Integer.parseInt(txtCantidad.getText().trim());

        double porcentaje = coordinador.obtenerPorcentaje(
                clienteActual.getTipoAfiliacion());
        double descuento  = coordinador.calcularDescuento(
                clienteActual.getTipoAfiliacion(), precio, cantidad);
        double total      = coordinador.calcularTotal(
                precio, cantidad, descuento);

        lblPrecioBase.setText("$" + (int)(precio * cantidad));
        lblDescuento.setText("- $" + (int) descuento
                + "  (" + (int) porcentaje + "% afiliacion tipo "
                + clienteActual.getTipoAfiliacion() + ")");
        lblTotal.setText("$" + (int) total);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalcular) {
            calcular();
        }

        if (e.getSource() == btnComprar) {
            boolean cantidadOk = coordinador.validarNumero(txtCantidad.getText());
            if (cantidadOk == false) {
                lblMensaje.setText("Calcule primero antes de comprar.");
                lblMensaje.setForeground(Color.RED);
                return;
            }

            int indice = cmbProducto.getSelectedIndex();

            ProductoDTO producto = new ProductoDTO();
            producto.setNombre(nombresProductos[indice]);
            producto.setMarca(marcasProductos[indice]);
            producto.setModelo(modelosProductos[indice]);
            producto.setVoltaje(voltajesProductos[indice]);
            producto.setPrecio(preciosProductos[indice]);

            int cantidad = Integer.parseInt(txtCantidad.getText().trim());

            VentaDTO venta = coordinador.procesarCompra(
                    clienteActual, producto, cantidad);
            setVisible(false);
            coordinador.mostrarVentanaResultado(venta);
        }

        if (e.getSource() == btnCancelar) {
            setVisible(false);
            coordinador.reiniciarSistema();
        }
    }
}
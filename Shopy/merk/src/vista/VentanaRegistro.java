package vista;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.SwingConstants;
import controlador.Coordinador;
import modelo.dto.ClienteDTO;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

@SuppressWarnings("serial")
public class VentanaRegistro extends JDialog implements ActionListener {

    private Coordinador  coordinador;
    private JTextField   txtNombre;
    private JTextField   txtTelefono;
    private JComboBox    cmbTipo;
    private JLabel       lblMensaje;
    private JButton      btnContinuar;
    private JButton      btnLimpiar;

    public VentanaRegistro(VentanaPrincipal parent, boolean modal) {
        super(parent, modal);
        setTitle("Registro de Cliente");
        setSize(420, 300);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    @SuppressWarnings("unchecked")
	private void iniciarComponentes() {
        JLabel lblTitulo = new JLabel("DATOS DEL CLIENTE");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 10, 420, 30);
        getContentPane().add(lblTitulo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 55, 90, 25);
        getContentPane().add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(130, 55, 260, 25);
        getContentPane().add(txtNombre);

        JLabel lblTelefono = new JLabel("Telefono:");
        lblTelefono.setBounds(30, 95, 90, 25);
        getContentPane().add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(130, 95, 180, 25);
        getContentPane().add(txtTelefono);

        JLabel lblTipo = new JLabel("Afiliacion:");
        lblTipo.setBounds(30, 135, 90, 25);
        getContentPane().add(lblTipo);

        String[] opciones = {"Seleccione...",
                             "A - 40% descuento",
                             "B - 20% descuento",
                             "C - 10% descuento"};
        cmbTipo = new JComboBox(opciones);
        cmbTipo.setBounds(130, 135, 260, 25);
        getContentPane().add(cmbTipo);

        btnContinuar = new JButton("Continuar");
        btnContinuar.setBounds(60, 185, 140, 35);
        btnContinuar.addActionListener(this);
        getContentPane().add(btnContinuar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(220, 185, 140, 35);
        btnLimpiar.addActionListener(this);
        getContentPane().add(btnLimpiar);

        lblMensaje = new JLabel("");
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        lblMensaje.setBounds(20, 232, 380, 25);
        getContentPane().add(lblMensaje);
    }

    public void limpiarFormulario() {
        txtNombre.setText("");
        txtTelefono.setText("");
        cmbTipo.setSelectedIndex(0);
        lblMensaje.setText("");
        txtNombre.setBackground(Color.WHITE);
        txtTelefono.setBackground(Color.WHITE);
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnContinuar) {
            String nombre   = txtNombre.getText();
            String telefono = txtTelefono.getText();

            String seleccion = (String) cmbTipo.getSelectedItem();
            String tipo = "";
            if (seleccion != null && !seleccion.equals("Seleccione...")) {
                tipo = String.valueOf(seleccion.charAt(0));
            }

            boolean todo_ok = coordinador.validarCliente(nombre, telefono, tipo);

            if (coordinador.validarTexto(nombre) == false) {
                txtNombre.setBackground(new Color(255, 200, 200));
            } else {
                txtNombre.setBackground(Color.WHITE);
            }

            if (telefono.trim().equals("")) {
                txtTelefono.setBackground(new Color(255, 200, 200));
            } else {
                txtTelefono.setBackground(Color.WHITE);
            }

            if (todo_ok == true) {
                ClienteDTO cliente = new ClienteDTO();
                cliente.setNombre(nombre);
                cliente.setTelefono(telefono);
                cliente.setTipoAfiliacion(tipo);
                setVisible(false);
                coordinador.mostrarVentanaCompra(cliente);
            } else {
                lblMensaje.setText("Complete todos los campos correctamente.");
                lblMensaje.setForeground(Color.RED);
            }
        }

        if (e.getSource() == btnLimpiar) {
            limpiarFormulario();
        }
    }
}
package vista;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import controlador.Coordinador;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

@SuppressWarnings("serial")
public class VentanaPrincipal extends JFrame implements ActionListener {

    private Coordinador coordinador;
    private JButton btnNuevaVenta;
    private JButton btnHistorial;
    private JButton btnSalir;

    public VentanaPrincipal() {
        setTitle("TEGNO - Sistema de Ventas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 480, 360);
        JPanel panel = new JPanel();
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setLayout(null);
        setContentPane(panel);
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        JLabel lblTitulo = new JLabel("TEGNO");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 20, 480, 40);
        getContentPane().add(lblTitulo);

        JLabel lblSub = new JLabel("Sistema de Gestion de Inventario y Ventas");
        lblSub.setFont(new Font("Arial", Font.PLAIN, 13));
        lblSub.setHorizontalAlignment(SwingConstants.CENTER);
        lblSub.setBounds(0, 65, 480, 25);
        getContentPane().add(lblSub);

        JSeparator separador = new JSeparator();
        separador.setBounds(40, 100, 400, 2);
        getContentPane().add(separador);

        btnNuevaVenta = new JButton("Nueva Venta");
        btnNuevaVenta.setFont(new Font("Arial", Font.PLAIN, 14));
        btnNuevaVenta.setBounds(100, 130, 280, 45);
        btnNuevaVenta.addActionListener(this);
        getContentPane().add(btnNuevaVenta);

        btnHistorial = new JButton("Ver Historial de Ventas");
        btnHistorial.setFont(new Font("Arial", Font.PLAIN, 14));
        btnHistorial.setBounds(100, 190, 280, 45);
        btnHistorial.addActionListener(this);
        getContentPane().add(btnHistorial);

        btnSalir = new JButton("Salir");
        btnSalir.setFont(new Font("Arial", Font.PLAIN, 14));
        btnSalir.setBounds(100, 250, 280, 40);
        btnSalir.addActionListener(this);
        getContentPane().add(btnSalir);
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnNuevaVenta) {
            coordinador.mostrarVentanaRegistro();
        }
        if (e.getSource() == btnHistorial) {
            coordinador.mostrarVentanaHistorial();
        }
        if (e.getSource() == btnSalir) {
            System.exit(0);
        }
    }
}
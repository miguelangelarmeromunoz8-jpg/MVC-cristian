package vista;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JEditorPane;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import controlador.Coordinador;
import modelo.dto.VentaDTO;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

@SuppressWarnings("serial")
public class VentanaResultado extends JDialog implements ActionListener {

    private Coordinador coordinador;
    private JEditorPane editorFactura;
    private JButton     btnNuevaVenta;
    private JButton     btnHistorial;
    private JButton     btnCerrar;

    public VentanaResultado(VentanaPrincipal parent, boolean modal) {
        super(parent, modal);
        setTitle("Factura de Compra");
        setSize(500, 440);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        JLabel lblTitulo = new JLabel("COMPROBANTE DE VENTA");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 10, 500, 30);
        getContentPane().add(lblTitulo);

        editorFactura = new JEditorPane();
        editorFactura.setContentType("text/html");
        editorFactura.setEditable(false);
        JScrollPane scroll = new JScrollPane(editorFactura);
        scroll.setBounds(20, 48, 460, 300);
        getContentPane().add(scroll);

        btnNuevaVenta = new JButton("Nueva Venta");
        btnNuevaVenta.setBounds(20, 365, 140, 35);
        btnNuevaVenta.addActionListener(this);
        getContentPane().add(btnNuevaVenta);

        btnHistorial = new JButton("Ver Historial");
        btnHistorial.setBounds(180, 365, 140, 35);
        btnHistorial.addActionListener(this);
        getContentPane().add(btnHistorial);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(340, 365, 140, 35);
        btnCerrar.addActionListener(this);
        getContentPane().add(btnCerrar);
    }

    public void mostrarFactura(VentaDTO venta) {
        String html = coordinador.generarHTMLFactura(venta);
        editorFactura.setText(html);
        editorFactura.setCaretPosition(0);
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnNuevaVenta) {
            setVisible(false);
            coordinador.reiniciarSistema();
            coordinador.mostrarVentanaRegistro();
        }
        if (e.getSource() == btnHistorial) {
            setVisible(false);
            coordinador.mostrarVentanaHistorial();
        }
        if (e.getSource() == btnCerrar) {
            setVisible(false);
        }
    }
}
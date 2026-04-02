package vista;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JPanel;
import javax.swing.DefaultListModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import controlador.Coordinador;
import modelo.dto.VentaDTO;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

@SuppressWarnings("serial")
public class VentanaHistorial extends JDialog implements ActionListener {

    private Coordinador       coordinador;
    private JList             listaVentas;
    private DefaultListModel  modeloLista;
    private ArrayList         ventasActuales;
    private JLabel            lblTotal;
    private JButton           btnCerrar;

    public VentanaHistorial(VentanaPrincipal parent, boolean modal) {
        super(parent, modal);
        setTitle("Historial de Ventas");
        setBounds(100, 100, 520, 420);
        JPanel panel = new JPanel();
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.setLayout(null);
        setContentPane(panel);
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        JLabel lblTitulo = new JLabel("HISTORIAL DE VENTAS - TEGNO");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 5, 510, 28);
        getContentPane().add(lblTitulo);

        modeloLista = new DefaultListModel();
        listaVentas = new JList(modeloLista);
        listaVentas.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(listaVentas);
        scroll.setBounds(10, 40, 490, 300);
        getContentPane().add(scroll);

        lblTotal = new JLabel("Total ventas: $0");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 13));
        lblTotal.setBounds(10, 348, 350, 25);
        getContentPane().add(lblTotal);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(370, 345, 130, 32);
        btnCerrar.addActionListener(this);
        getContentPane().add(btnCerrar);
    }

    public void cargarHistorial() {
        modeloLista.clear();
        ventasActuales = coordinador.obtenerHistorial();
        double sumaTotal = 0;

        if (ventasActuales.size() == 0) {
            modeloLista.addElement("  No hay ventas registradas aun.");
        } else {
            for (int i = 0; i < ventasActuales.size(); i++) {
                VentaDTO v = (VentaDTO) ventasActuales.get(i);
                String linea = "  #" + (i + 1)
                        + "  Cliente: " + v.getCliente().getNombre()
                        + "  -  Producto: " + v.getProducto().getNombre()
                        + "  -  Tipo: " + v.getCliente().getTipoAfiliacion()
                        + "  -  Total: $" + (int) v.getTotalFinal();
                modeloLista.addElement(linea);
                sumaTotal = sumaTotal + v.getTotalFinal();
            }
        }

        lblTotal.setText("Total acumulado: $" + (int) sumaTotal
                + "  (" + ventasActuales.size() + " ventas)");
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCerrar) {
            setVisible(false);
        }
    }
}
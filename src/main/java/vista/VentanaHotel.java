package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Ventana del sistema. ENTREGADA POR EL DOCENTE: no necesita modificarla.
 * Solo captura datos (getters) y muestra resultados (mostrar).
 */
public class VentanaHotel extends JFrame {

    private JTextField txtNumero;
    private JComboBox<String> cmbTipo;
    private JTextField txtCapacidad;
    private JTextField txtPrecio;
    private JButton btnRegistrarHabitacion;
    private JButton btnVerEstado;
    private JTextField txtDocumento;
    private JTextField txtNombre;
    private JTextField txtPersonas;
    private JTextField txtNoches;
    private JComboBox<String> cmbTipoReserva;
    private JButton btnReservar;
    private JTextField txtNumeroDano;
    private JButton btnReportarDano;
    private JTextArea areaResultados;

    public VentanaHotel() {
        setTitle("HOTEL UFPS - Reservas y reasignacion");
        setSize(980, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtNumero = new JTextField();
        txtNumero.setName("txtNumero");
        cmbTipo = new JComboBox<>(new String[]{"SENCILLA", "DOBLE", "SUITE"});
        cmbTipo.setName("cmbTipo");
        txtCapacidad = new JTextField();
        txtCapacidad.setName("txtCapacidad");
        txtPrecio = new JTextField();
        txtPrecio.setName("txtPrecio");
        btnRegistrarHabitacion = new JButton("Registrar habitacion");
        btnRegistrarHabitacion.setActionCommand("REGISTRAR_HABITACION");
        btnVerEstado = new JButton("Ver estado");
        btnVerEstado.setActionCommand("VER_ESTADO");
        txtDocumento = new JTextField();
        txtDocumento.setName("txtDocumento");
        txtNombre = new JTextField();
        txtNombre.setName("txtNombre");
        txtPersonas = new JTextField();
        txtPersonas.setName("txtPersonas");
        txtNoches = new JTextField();
        txtNoches.setName("txtNoches");
        cmbTipoReserva = new JComboBox<>(new String[]{"SENCILLA", "DOBLE", "SUITE"});
        cmbTipoReserva.setName("cmbTipoReserva");
        btnReservar = new JButton("Reservar");
        btnReservar.setActionCommand("RESERVAR");
        txtNumeroDano = new JTextField();
        txtNumeroDano.setName("txtNumeroDano");
        btnReportarDano = new JButton("Reportar dano");
        btnReportarDano.setActionCommand("REPORTAR_DANO");
        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel columna = new JPanel();
        columna.setLayout(new BoxLayout(columna, BoxLayout.Y_AXIS));
        JPanel p1 = new JPanel(new GridLayout(5, 2, 5, 5));
        p1.setBorder(BorderFactory.createTitledBorder("RF1. Habitaciones"));
        p1.add(new JLabel("Numero:"));
        p1.add(txtNumero);
        p1.add(new JLabel("Tipo:"));
        p1.add(cmbTipo);
        p1.add(new JLabel("Capacidad (personas):"));
        p1.add(txtCapacidad);
        p1.add(new JLabel("Precio por noche:"));
        p1.add(txtPrecio);
        p1.add(btnRegistrarHabitacion);
        p1.add(btnVerEstado);
        columna.add(p1);
        JPanel p2 = new JPanel(new GridLayout(6, 2, 5, 5));
        p2.setBorder(BorderFactory.createTitledBorder("RF2. Reservar"));
        p2.add(new JLabel("Documento:"));
        p2.add(txtDocumento);
        p2.add(new JLabel("Nombre:"));
        p2.add(txtNombre);
        p2.add(new JLabel("Personas:"));
        p2.add(txtPersonas);
        p2.add(new JLabel("Noches:"));
        p2.add(txtNoches);
        p2.add(new JLabel("Tipo deseado:"));
        p2.add(cmbTipoReserva);
        p2.add(new JLabel(""));
        p2.add(btnReservar);
        columna.add(p2);
        JPanel p3 = new JPanel(new GridLayout(2, 2, 5, 5));
        p3.setBorder(BorderFactory.createTitledBorder("RF3. Reportar dano"));
        p3.add(new JLabel("Numero habitacion:"));
        p3.add(txtNumeroDano);
        p3.add(new JLabel(""));
        p3.add(btnReportarDano);
        columna.add(p3);

        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(columna, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(areaResultados);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));

        setLayout(new BorderLayout(8, 8));
        add(izquierda, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
    }

    public void agregarOyente(ActionListener oyente) {
        btnRegistrarHabitacion.addActionListener(oyente);
        btnVerEstado.addActionListener(oyente);
        btnReservar.addActionListener(oyente);
        btnReportarDano.addActionListener(oyente);
    }

    public String getNumero() {
        return txtNumero.getText().trim();
    }
    public String getTipo() {
        return (String) cmbTipo.getSelectedItem();
    }
    public String getCapacidad() {
        return txtCapacidad.getText().trim();
    }
    public String getPrecio() {
        return txtPrecio.getText().trim();
    }
    public String getDocumento() {
        return txtDocumento.getText().trim();
    }
    public String getNombre() {
        return txtNombre.getText().trim();
    }
    public String getPersonas() {
        return txtPersonas.getText().trim();
    }
    public String getNoches() {
        return txtNoches.getText().trim();
    }
    public String getTipoReserva() {
        return (String) cmbTipoReserva.getSelectedItem();
    }
    public String getNumeroDano() {
        return txtNumeroDano.getText().trim();
    }

    public void mostrar(String texto) {
        areaResultados.append(texto + "\n\n");
        areaResultados.setCaretPosition(areaResultados.getDocument().getLength());
    }
}

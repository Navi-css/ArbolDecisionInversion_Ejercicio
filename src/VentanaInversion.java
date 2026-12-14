import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// ventana principal, el diseño esta en VentanaInversion.form
public class VentanaInversion extends JFrame implements ActionListener {

    // componentes del .form
    private JPanel panelPrincipal;

    // pestaña evaluar
    private JTextField txtNombre;
    private JSpinner spnEdad;
    private JTextField txtMonto;
    private JSpinner spnPlazo;
    private JComboBox<String> cmbRiesgo;
    private JCheckBox chkFondo;
    private JButton btnEvaluar;
    private JButton btnLimpiar;
    private JButton btnEjemplo;
    private JTextArea txtResultado;

    // pestaña preguntas
    private JLabel lblPregunta;
    private JButton btnSi;
    private JButton btnNo;
    private JButton btnReiniciar;
    private JTextArea txtCamino;

    // pestaña arbol
    private JLabel lblDatos;
    private JTextArea txtArbol;

    private ArbolDecision arbol = new ArbolDecision();
    private Nodo actual;  // nodo en el que va el modo preguntas

    public VentanaInversion() {
        setContentPane(panelPrincipal);
        setTitle("árbol de decisión - inversiones");
        setSize(920, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        spnEdad.setModel(new SpinnerNumberModel(20, 18, 99, 1));
        spnPlazo.setModel(new SpinnerNumberModel(1, 1, 40, 1));

        btnEvaluar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnEjemplo.addActionListener(this);
        btnSi.addActionListener(this);
        btnNo.addActionListener(this);
        btnReiniciar.addActionListener(this);

        mostrarArbol();
        reiniciarPreguntas();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnEvaluar) {
            evaluar();
        } else if (e.getSource() == btnLimpiar) {
            limpiar();
        } else if (e.getSource() == btnEjemplo) {
            cargarEjemplo();
        } else if (e.getSource() == btnSi) {
            responder(true);
        } else if (e.getSource() == btnNo) {
            responder(false);
        } else if (e.getSource() == btnReiniciar) {
            reiniciarPreguntas();
        }
    }

    // lee los datos, recorre el arbol y muestra la recomendacion
    private void evaluar() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "escribe el nombre");
            return;
        }
        double monto;
        try {
            monto = Double.parseDouble(txtMonto.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "el monto debe ser un número");
            return;
        }
        if (monto <= 0) {
            JOptionPane.showMessageDialog(this, "el monto debe ser mayor a 0");
            return;
        }

        int edad = (int) spnEdad.getValue();
        int plazo = (int) spnPlazo.getValue();
        String riesgo = (String) cmbRiesgo.getSelectedItem();
        boolean fondo = chkFondo.isSelected();

        Inversionista inv = new Inversionista(nombre, edad, monto, plazo, riesgo, fondo);
        Nodo hoja = arbol.evaluar(inv);
        double total = arbol.proyectar(monto, hoja.tasa, plazo);

        String texto = "hola " + nombre + ", este fue el camino en el árbol:\n\n";
        for (int i = 0; i < arbol.camino.size(); i++) {
            texto += (i + 1) + ". " + arbol.camino.get(i) + "\n";
        }
        texto += "\nrecomendación: " + hoja.inversion + "\n";
        texto += hoja.explicacion + "\n\n";
        texto += "riesgo: " + hoja.riesgo + "\n";
        texto += "rendimiento aproximado: " + hoja.tasa + "% al año\n";
        texto += "si inviertes $" + String.format("%.2f", monto) + " por " + plazo + " año(s) tendrías cerca de $" + String.format("%.2f", total) + "\n";
        texto += "ganancia estimada: $" + String.format("%.2f", total - monto);
        txtResultado.setText(texto);
    }

    private void limpiar() {
        txtNombre.setText("");
        txtMonto.setText("");
        spnEdad.setValue(20);
        spnPlazo.setValue(1);
        cmbRiesgo.setSelectedIndex(0);
        chkFondo.setSelected(false);
        txtResultado.setText("");
    }

    // datos de prueba para la exposicion
    private void cargarEjemplo() {
        txtNombre.setText("carlos");
        spnEdad.setValue(24);
        txtMonto.setText("5000");
        spnPlazo.setValue(5);
        cmbRiesgo.setSelectedItem("alta");
        chkFondo.setSelected(true);
        evaluar();
    }

    // modo preguntas: empieza otra vez desde la raiz
    private void reiniciarPreguntas() {
        actual = arbol.raiz;
        txtCamino.setText("");
        lblPregunta.setText(actual.pregunta);
        btnSi.setEnabled(true);
        btnNo.setEnabled(true);
    }

    // baja por la rama del si o del no
    private void responder(boolean respuesta) {
        txtCamino.append(actual.pregunta + (respuesta ? "  -> sí\n" : "  -> no\n"));
        if (respuesta) {
            actual = actual.si;
        } else {
            actual = actual.no;
        }

        if (actual.hoja) {
            lblPregunta.setText("te conviene: " + actual.inversion);
            txtCamino.append("\nrecomendación: " + actual.inversion + "\n" + actual.explicacion
                    + "\nriesgo " + actual.riesgo + ", rendimiento aproximado " + actual.tasa + "% al año");
            btnSi.setEnabled(false);
            btnNo.setEnabled(false);
        } else {
            lblPregunta.setText(actual.pregunta);
        }
    }

    // pestaña arbol: dibujo en texto y unos datos del arbol
    private void mostrarArbol() {
        txtArbol.setText(arbol.mostrar());
        lblDatos.setText("nodos:" + arbol.contarNodos(arbol.raiz)
                + "preguntas:" + (arbol.contarNodos(arbol.raiz) - arbol.contarHojas(arbol.raiz))
                + "hojas (inversiones):" + arbol.contarHojas(arbol.raiz)
                + "altura:" + arbol.altura(arbol.raiz));
    }

    public static void main(String[] args) {
        VentanaInversion ventana = new VentanaInversion();
        ventana.setVisible(true);
    }
}

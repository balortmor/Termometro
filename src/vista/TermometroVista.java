package vista;

import javax.swing.*;
import java.awt.*;

public class TermometroVista extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public JTextField txtCelsius;
    public JTextField txtFahrenheit;
    public JButton btnCtoF;
    public JButton btnFtoC;

    public TermometroVista() {
        setTitle("Conversión de temperaturas");
        setSize(400, 150);
        setLayout(new GridLayout(3, 2, 5, 5));

        JLabel lblCelsius = new JLabel("Celsius");
        JLabel lblFahrenheit = new JLabel("Fahrenheit");

        txtCelsius = new JTextField();
        txtFahrenheit = new JTextField();

        btnCtoF = new JButton("Celsius a Fahrenheit");
        btnFtoC = new JButton("Fahrenheit a Celsius");

        add(lblCelsius);
        add(txtCelsius);
        add(lblFahrenheit);
        add(txtFahrenheit);
        add(btnCtoF);
        add(btnFtoC);

        setVisible(true);
    }
}

package controlador;

import modelo.Temperatura;
import vista.TermometroVista;
import java.awt.event.*;
import java.util.Locale;
import javax.swing.JOptionPane;

public class TermometroControlador {

    private Temperatura modelo;
    private TermometroVista vista;

    public TermometroControlador(Temperatura modelo, TermometroVista vista) {
        this.modelo = modelo;
        this.vista = vista;

        this.vista.btnCtoF.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                convertirCelsiusAFahrenheit();
            }
        });

        this.vista.btnFtoC.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                convertirFahrenheitACelsius();
            }
        });
     // Control del cierre desde el controlador
        this.vista.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                
            }
        });
    }

    private void convertirCelsiusAFahrenheit() {
        try {
            String texto = vista.txtCelsius.getText().replace(',', '.');
            double celsius = Double.parseDouble(texto);
            double fahrenheit = modelo.celsiusAFahrenheit(celsius);
            vista.txtFahrenheit.setText(String.format(Locale.US, "%.2f", fahrenheit));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Introduce un número válido en Celsius");
        }
    }

    private void convertirFahrenheitACelsius() {
        try {
            String texto = vista.txtFahrenheit.getText().replace(',', '.');
            double fahrenheit = Double.parseDouble(texto);
            double celsius = modelo.fahrenheitACelsius(fahrenheit);
            vista.txtCelsius.setText(String.format(Locale.US, "%.2f", celsius));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Introduce un número válido en Fahrenheit");
        }
    }
}

import modelo.Temperatura;
import vista.TermometroVista;
import controlador.TermometroControlador;

public class Main {
    public static void main(String[] args) {
        Temperatura modelo = new Temperatura();
        TermometroVista vista = new TermometroVista();
        new TermometroControlador(modelo, vista);
    }
}

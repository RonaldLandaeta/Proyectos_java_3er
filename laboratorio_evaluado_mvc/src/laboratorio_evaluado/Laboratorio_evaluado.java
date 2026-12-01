package laboratorio_evaluado;

import javax.swing.SwingUtilities;
import laboratorio_evaluado.controlador.ControladorDrones;
import laboratorio_evaluado.modelo.Validaciones;
import laboratorio_evaluado.persistencia.IRepositorioDrones;
import laboratorio_evaluado.persistencia.RepositorioJsonDrones;
import laboratorio_evaluado.vista.Tema;
import laboratorio_evaluado.vista.VistaGestionDrones;

public class Laboratorio_evaluado {

    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Tema.instalarTema();

                VistaGestionDrones vista = new VistaGestionDrones();
                Validaciones validaciones = new Validaciones();
                IRepositorioDrones repositorio = new RepositorioJsonDrones("entregas_drones.json");

                new ControladorDrones(vista, validaciones, repositorio);
                vista.setVisible(true);
            }
        });
    }
}

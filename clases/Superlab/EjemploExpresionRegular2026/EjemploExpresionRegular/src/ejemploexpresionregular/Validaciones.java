/**
 *
 * @author Lia
 */
package ejemploexpresionregular;

import java.util.Scanner;


public class Validaciones {
    Scanner datos = new Scanner(System.in);
    
      
    public String validarCadena(String mensaje, String patron, String mensajeError) {
        String entrada;
        while (true) {
            System.out.print(mensaje);
            entrada = datos.nextLine();
            if (entrada.matches(patron)) 
                return entrada;
            else 
                System.out.println("Error: " + mensajeError);
       }
    }
        
   
  
}



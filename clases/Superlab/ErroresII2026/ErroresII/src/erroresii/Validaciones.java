package erroresii;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Lia
 */
public class Validaciones {
   
    Scanner datos = new Scanner(System.in);
    
    public int validarNumero(){
        int nume = 0;
        boolean infinito = true;
        do {
          try 
           {
              System.out.print("Indica Id Producto entre 1000 y 2000: ");
              nume = datos.nextInt();
              if (nume < 1000 || nume > 2000)
                  System.out.println("Error el numero debe estar entre 1000 y 2000");
              else
                   infinito = false;
            }  
           catch (InputMismatchException loquesea){
               System.out.println("Error, el tipo de datos debe ser numerico entero");
               datos.nextLine(); 
           }    
        }
       while (infinito);
       return nume;
    }   
 
    public String validarCadena(String mensaje, String patron, String mensajeError) {
        String entrada;
        datos.nextLine();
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
    


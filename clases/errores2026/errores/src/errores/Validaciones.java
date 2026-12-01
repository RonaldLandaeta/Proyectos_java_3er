package errores;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Lia
 */
public class Validaciones {
    
    public int validarNumero(){
        int nume = 0;
        boolean infinito = true;
        Scanner datos = new Scanner(System.in);
        do {
          try 
           {
              System.out.print("Indica numero entre 10 y 20: ");
              nume = datos.nextInt();
              if (nume < 10 || nume > 20)
                  System.out.println("Error el numero debe estar entre 10 y 20");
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
    
}

/**
 *
 * @author Lia
 */
package laboratoriodeejemplo;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;


public class Validaciones {
    Scanner datos = new Scanner(System.in);
    
    public int validarEntero(String mensaje, String mensajeE, int liminf, int limsup ){
      boolean infinito = true; String entrada;
      int entero=0;
      do
      {
       try
         {
            System.out.print("Indica "+mensaje);
            entrada = datos.nextLine().trim(); 
            entero = Integer.parseInt(entrada);
            if (entero < liminf || entero > limsup) 
                 System.out.println("Error "+mensajeE+" debe estar entre "+liminf+" y "+limsup);
            else
                 infinito = false;
         }
         catch (NumberFormatException  objeto){
             System.out.println("Error "+ mensajeE + " no es  un numero entero ");
         }
      }
      while (infinito);
      
     return entero;
    }
   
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
        
   
    public LocalDate validarFecha(String mensaje, String mensajeError) {
        
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                                                 .withResolverStyle(ResolverStyle.STRICT);
        LocalDate fechaValida = null;
        while (fechaValida == null) {
            try {
                System.out.print(mensaje);
                String entrada = datos.nextLine().trim();
                LocalDate fecha = LocalDate.parse(entrada, dtf);
             
                if (fecha.getYear() < 2000 || fecha.getYear() > 2026) {
                    System.out.println("Error: El año debe estar entre 2000 y 2026.");
                } else {
                    fechaValida = fecha;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Error: " + mensajeError);
            }
        }
        return fechaValida;
    }
}



package errores;

import java.util.Scanner;


public class Excepciones {
    private int numero;
    private String descripcion;
    
    Validaciones validar = new Validaciones();
    
    public void leerDatos(){
        Scanner datos = new Scanner(System.in);
        numero=validar.validarNumero();
        System.out.print("Indica descripcion: ");
        descripcion = datos.nextLine();
   }
            
    public void imprimirDatos(){
        System.out.println("*****************************");
        System.out.println("Numero: "+numero);
        System.out.println("Descripcion: "+descripcion);
        System.out.println("*****************************");
    }       
    
    
    
}

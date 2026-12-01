package erroresii;


public class Excepciones {
    private int numero;
    private String descripcion;
    
    Validaciones validar = new Validaciones();
    
    public void leerDatos(){
        numero=validar.validarNumero();
      //  descripcion = validar.validarCadena("Descripcion del Producto: ", "^[A-Z]{1}[a-zA-Z ]{2,29}$", "Cadena no cumple con formato especificado");
      descripcion = validar.validarCadena("Descripcion del Producto: ", "^[A-Z]{1}[a-zA-Z ]{2,29}$", "\n  - Debe iniciar con 1 letra MAYÚSCULA.\n  - Puede incluir letras, números y espacios.\n  - Longitud total: entre 3 y 30 caracteres.");
    
    }
            
    public void imprimirDatos(){
        System.out.println("*****************************");
        System.out.println("Numero: "+numero);
        System.out.println("Descripcion: "+descripcion);
        System.out.println("*****************************");
    }       
    
    
    
}

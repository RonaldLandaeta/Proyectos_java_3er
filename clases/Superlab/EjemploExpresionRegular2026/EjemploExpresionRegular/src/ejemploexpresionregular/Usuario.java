package ejemploexpresionregular;

/**
 *
 * @author Lia
 */
public class Usuario {
    private String login;
    private String password;
    
    Validaciones validar = new Validaciones();
    
    public void imprimirDatos(){
        System.out.println("****************************************");
        System.out.println("Usuario: " + login);
        System.out.println("Password: " + password);
        System.out.println("****************************************");
    }
       
    public void leerDatos() {
        // Validación de Login (3 letras + 4 a 12 caracteres alfanuméricos)
        login = validar.validarCadena(
            "Login (3 letras iniciales, total 7-15 caracteres): ", 
            "^[A-Za-z]{3}[A-Za-z0-9]{4,12}$", 
            "El login debe iniciar con 3 letras y tener una longitud total entre 7 y 15 caracteres."
        );

        String mensajePass = "Password (min 8, max 15, requiere: A-Z, a-z, 0-9 y [= * $ # !]): ";
        // Validación de Password con Lookaheads
        String patronPass = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[=*$#!]).{8,15}$";
        String errorPass = "El password no cumple con los requisitos de seguridad.";
        
        password = validar.validarCadena(mensajePass, patronPass, errorPass);
    }     
}

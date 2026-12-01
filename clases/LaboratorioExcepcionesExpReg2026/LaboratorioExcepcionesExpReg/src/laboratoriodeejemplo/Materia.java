/**
 *
 * @author Lia
 */
package laboratoriodeejemplo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Materia {
    private int codigo;
    private String nombre;
    private String tipo; //Obligatoria, Electiva
    private int semestre;
    private String fechaRegistro;

    Validaciones validar = new Validaciones();
        
    public void imprimirDatos(){
        System.out.println("*************************************************");
        System.out.println("Codigo de la Materia: "+codigo);
        System.out.println("Nombre de la Materia: "+nombre);
        System.out.println("Tipo de Materia: "+tipo );
        System.out.println("Semestre de la Materia: "+semestre);
        System.out.println("Fecha de registro de la Materia: "+fechaRegistro);
        System.out.println("**************************************************");
    }
       
    public void leerDatos() {
        codigo = validar.validarEntero("Codigo de la materia entre 10000 y 99999: ", "Codigo de la materia", 10000, 99999);
        nombre = validar.validarCadena("Indica Nombre de la materia: ", "^[A-Za-z]{6}[A-Za-z 0-9]*$", 
                "El nombre debe iniciar con cuatro letras y luego contener solo letras y numeros.");
        semestre = validar.validarEntero("Semestre entre 1 y 8: ", "Semestre", 1, 8);
        tipo = validar.validarCadena("Indica Tipo de la materia (Obligatoria o Electiva): ", 
                "^(?i)(Electiva|Obligatoria)$", "El tipo de materia debe ser 'Electiva' u 'Obligatoria'.");

    // DEBEN COLOCAR EN COMENTARIO LA LLAMADA QUE SE COLOCA A CONTINUACION SI DESEAN USAR
   // UNA EXPRESION REGULAR . PARA ESTE EJEMPLO SE ESTA VALIDANDO LA FECHA A TRAVES DE LOCALDATE
   
  // VALIDACION CON LOCALDATE  
   LocalDate fechaLocal = validar.validarFecha("Ingrese la fecha de registro (dd/MM/yyyy): ", 
         "Formato incorrecto o fecha inexistente. Asegúrese de usar dd/MM/yyyy.");
        
   DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    fechaRegistro = fechaLocal.format(formatter);
    
 // VALIDACION CON EXPRESION REGULAR 
    // La fecha de registro se puede validar de dos formas con una 
   // expresion regular o con el uso de LocalDate. En este caso
   // se deja en comentario la expresion regular para utilizar LocalDate
   
//        String patronFecha =
//           "^(?:" +
//               // Meses con 31 días: 01,03,05,07,08,10,12
//              "(?:(0[1-9]|[12]\\d|3[01])/(?:(0[13578]|1[02]))/20(?:0\\d|1\\d|2[0-6]))|" +
//               // Meses con 30 días: 04,06,09,11
//               "(?:(0[1-9]|[12]\\d|30)/(?:(0[469]|11))/20(?:0\\d|1\\d|2[0-6]))|" +
//               // Febrero (días del 01 al 28) en cualquier año del rango
//               "(?:(0[1-9]|1\\d|2[0-8])/02/20(?:0\\d|1\\d|2[0-6]))|" +
//               // 29 de febrero, únicamente para años bisiestos válidos
//               "(29/02/(2000|2004|2008|2012|2016|2020|2024))" +
//           ")$";
//               
// 
//        fechaRegistro = validar.validarCadena("Ingrese la fecha de registro (dd/mm/yyyy): ", 
//                        patronFecha,
//                        "La fecha debe tener el formato dd/mm/yyyy, con día entre 01 y 31, mes entre 01 y 12 y año entre 2000 y 2026; además, 29/02 es válido solo en años bisiestos.");
//    
    
    }
}

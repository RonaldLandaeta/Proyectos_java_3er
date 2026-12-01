package superlab;

import java.util.Scanner;

public class CreadorDigital {
    protected String login;
    protected String NombreUsuario;
    protected String Nombre;
    protected int edad;
    protected String Plataforma;
    protected long segidores;
    protected long interacciones;
    protected double tasaenganche;
    protected boolean resumirFicha;

    private Validaciones validar = new Validaciones();

    // Constructor completo
    public CreadorDigital(String login, String NombreUsuario, String Nombre, int edad, String Plataforma, long segidores, long interacciones, double tasaenganche) {
        this.login = login;
        this.NombreUsuario = NombreUsuario;
        this.Nombre = Nombre;
        this.edad = edad;
        this.Plataforma = Plataforma;
        this.segidores = segidores;
        this.interacciones = interacciones;
        this.tasaenganche = tasaenganche;
    }

    // Constructor simplificado
    public CreadorDigital(String login, String NombreUsuario, String Nombre, String Plataforma) {
        this.login = login;
        this.NombreUsuario = NombreUsuario;
        this.Nombre = Nombre;
        this.edad = 0;
        this.Plataforma = Plataforma;
        this.segidores = 0;
        this.interacciones = 0;
        this.tasaenganche = 0.0;
    }

    // Método para leer y validar el login interactivamente por consola
    public void leerDatos() {
        this.login = validar.validarCadena(
            "Ingresa tu login: ", 
            "^@[A-Za-z0-9._]{2,19}$", 
            "El login debe iniciar con @ y tener una longitud total entre 3 y 20 caracteres."
        );
    }

    // Getters y Setters
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getNombreUsuario() { return NombreUsuario; }
    public void setNombreUsuario(String NombreUsuario) { this.NombreUsuario = NombreUsuario; }

    public String getNombre() { return Nombre; }
    public void setNombre(String Nombre) { this.Nombre = Nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getPlataforma() { return Plataforma; }
    public void setPlataforma(String Plataforma) { this.Plataforma = Plataforma; }

    public long getSegidores() { return segidores; }
    public void setSegidores(long segidores) { this.segidores = segidores; }

    public long getInteracciones() { return interacciones; }
    public void setInteracciones(long interacciones) { this.interacciones = interacciones; }

    public double getTasaenganche() { return tasaenganche; }
    public void setTasaenganche(double tasaenganche) { this.tasaenganche = tasaenganche; }

    public boolean isResumirFicha() { return resumirFicha; }
    public void setResumirFicha(boolean resumirFicha) { this.resumirFicha = resumirFicha; }

    public int calcularInfluencia() {
        if (segidores < 5000 || tasaenganche < 1.5) {
            return -1;
        } else if ((5000 <= segidores && segidores < 50000) || (1.5 <= tasaenganche && tasaenganche <= 3.0)) {
            return 0;
        } else if ((50000 <= segidores && segidores < 500000) || (3.0 <= tasaenganche && tasaenganche <= 5.0)) {
            return 1;
        } else if (segidores >= 500000 || tasaenganche > 5.0) {
            return 2;
        }
        return 3;
    }

    public String recomendarEstrategia() {
        if (segidores > 20000 && tasaenganche < 2.0) {
            return "Priorizar dinámicas interactivas directas en vivo y responder comentarios para recuperar audiencia.";
        } else if (tasaenganche >= 5.0) {
            return "Mantener formato actual e iniciar campañas de monetización / patrocinio.";
        } else {
            return "Incrementar la frecuencia de publicación y diversificar plataformas.";
        }
    }

    public void imprimirFicha() {
        System.out.println("Tu login es: " + login);
        System.out.println("Tu nombre de usuario es: " + NombreUsuario);
        System.out.println("Tu nombre de verdad es: " + Nombre);
        System.out.println("Tu edad es: " + edad);
        System.out.println("Plataforma asignada para la prueba: " + Plataforma);
        System.out.println("Tu número de seguidores es: " + segidores);
        System.out.println("Tu número de interacciones es: " + interacciones);
        System.out.println("Tu enganche actual es: " + tasaenganche);
        System.out.println("Tu influencia calculable es: " + calcularInfluencia());
        System.out.println("La estrategia recomendada es: " + recomendarEstrategia());
    }
}

// Clase de validación separada adecuadamente
class Validaciones {
    // Scanner compartido para evitar problemas de buffer al leer desde System.in
    public static final Scanner ENTRADA = new Scanner(System.in);
    private Scanner datos = ENTRADA;

    public String validarCadena(String mensaje, String patron, String mensajeError) {
        String entrada;
        while (true) {
            System.out.print(mensaje);
            entrada = datos.nextLine();
            if (entrada.matches(patron)) {
                return entrada;
            } else {
                System.out.println("Error: " + mensajeError);
            }
        }
    }
}
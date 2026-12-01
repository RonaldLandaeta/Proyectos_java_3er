/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package superlab;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase principal con un menu interactivo para probar las diferentes
 * funciones de CreadorDigital y AgenteAI.
 *
 * @author LAB_A154
 */
public class Superlab {

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private static final String PATRON_LOGIN = "^@[A-Za-z0-9._]{2,19}$";
    private static final Scanner sc = Validaciones.ENTRADA;
    private static final Validaciones validaciones = new Validaciones();

    private static CreadorDigital creador = null;
    private static AgenteAI agente = null;
    private static CreadorDigital activo = null;
    private static boolean esAgente = false;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ejecutarDemostracion();
        System.out.println();
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            try {
                switch (opcion) {
                    case 1:
                        crearCreadorDigital();
                        break;
                    case 2:
                        crearAgenteAI();
                        break;
                    case 3:
                        leerYValidarLogin();
                        break;
                    case 4:
                        break;
                    case 5:
                        calcularInfluencia();
                        break;
                    case 6:
                        recomendarEstrategiaCreador();
                        break;
                    case 7:
                        recomendarEstrategiaIA();
                        break;
                    case 8:
                        imprimirFicha();
                        break;
                    case 9:
                        alternarResumenFicha();
                        break;
                    case 10:
                        break;
                    case 0:
                        System.out.println("Saliendo del Superlab. Hasta luego.");
                        break;
                    default:
                        System.out.println("Opcion no valida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Ocurrio un error: " + e.getMessage());
            }
            System.out.println();
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("===== SUPERLAB - MENU PRINCIPAL =====");
        if (activo == null) {
            System.out.println("Objeto activo: ninguno");
        } else {
            System.out.println("Objeto activo: " + (esAgente ? "AgenteAI " : "CreadorDigital ")
                    + activo.getNombreUsuario());
        }
        System.out.println("1.  Crear Creador Digital");
        System.out.println("2.  Crear Agente AI");
        System.out.println("3.  Leer y validar login del objeto activo");
        System.out.println("5.  Calcular influencia del objeto activo");
        System.out.println("6.  Recomendar estrategia (Creador Digital)");
        System.out.println("7.  Recomendar estrategia IA (solo Agente AI)");
        System.out.println("8.  Imprimir ficha del objeto activo");
        System.out.println("9.  Alternar resumen de ficha (solo Agente AI)");
        System.out.println("0.  Salir");
    }

    private static void crearCreadorDigital() {
        String login = validaciones.validarCadena(
                "Ingresa tu login: ", PATRON_LOGIN,
                "El login debe iniciar con @ y tener una longitud total entre 3 y 20 caracteres.");
        System.out.print("Nombre de usuario: ");
        String usuario = sc.nextLine();
        System.out.print("Nombre real: ");
        String nombre = sc.nextLine();
        System.out.print("Crear con datos completos? (s/n): ");
        String resp = sc.nextLine().trim().toLowerCase();
        if (resp.equals("s")) {
            int edad = leerEntero("Edad: ");
            System.out.print("Plataforma: ");
            String plataforma = sc.nextLine();
            long segidores = leerLong("Numero de seguidores: ");
            long interacciones = leerLong("Numero de interacciones: ");
            double enganche = leerDouble("Tasa de enganche: ");
            creador = new CreadorDigital(login, usuario, nombre, edad, plataforma, segidores, interacciones, enganche);
        } else {
            System.out.print("Plataforma: ");
            String plataforma = sc.nextLine();
            creador = new CreadorDigital(login, usuario, nombre, plataforma);
        }
        activo = creador;
        esAgente = false;
        System.out.println("Creador digital creado correctamente.");
    }

    private static void crearAgenteAI() {
        String motor = "";
        while (motor.trim().isEmpty()) {
            System.out.print("Modelo/Motor de la IA: ");
            motor = sc.nextLine();
        }
        double costo = leerDouble("Costo de API mensual (USD): ");
        long tokens = leerLong("Cantidad de tokens mensuales: ");
        String login = validaciones.validarCadena(
                "Ingresa tu login: ", PATRON_LOGIN,
                "El login debe iniciar con @ y tener una longitud total entre 3 y 20 caracteres.");
        System.out.print("Nombre de usuario: ");
        String usuario = sc.nextLine();
        System.out.print("Nombre real: ");
        String nombre = sc.nextLine();
        int edad = leerEntero("Edad: ");
        System.out.print("Plataforma: ");
        String plataforma = sc.nextLine();
        long segidores = leerLong("Numero de seguidores: ");
        long interacciones = leerLong("Numero de interacciones: ");
        double enganche = leerDouble("Tasa de enganche: ");
        agente = new AgenteAI(motor, costo, tokens, usuario, nombre, edad, plataforma, segidores, interacciones, enganche);
        agente.setLogin(login);
        activo = agente;
        esAgente = true;
        System.out.println("Agente AI creado correctamente.");
    }

    private static void leerYValidarLogin() {
        if (activo == null) {
            System.out.println("No hay objeto activo. Cree uno primero.");
            return;
        }
        activo.leerDatos();
        System.out.println("Login actualizado: " + activo.getLogin());
    }


    private static void calcularInfluencia() {
        if (activo == null) {
            System.out.println("No hay objeto activo. Cree uno primero.");
            return;
        }
        int influencia = activo.calcularInfluencia();
        System.out.println("Influencia calculada: " + influencia);
        switch (influencia) {
            case -1:
                System.out.println("Resultado: Influencia baja. Conviene aumentar seguidores y enganche.");
                break;
            case 0:
                System.out.println("Resultado: Influencia basica/normal.");
                break;
            case 1:
                System.out.println("Resultado: Influencia media-alta.");
                break;
            case 2:
                System.out.println("Resultado: Influencia alta/muy alta.");
                break;
            case 3:
                System.out.println("Resultado: Influencia por encima de los umbrales establecidos.");
                break;
            default:
                System.out.println("Resultado: Valor no reconocido.");
        }
    }

    private static void recomendarEstrategiaCreador() {
        if (activo == null) {
            System.out.println("No hay objeto activo. Cree uno primero.");
            return;
        }
        System.out.println("Estrategia recomendada: " + activo.recomendarEstrategia());
    }

    private static void recomendarEstrategiaIA() {
        if (!esAgente || !(activo instanceof AgenteAI)) {
            System.out.println("El objeto activo no es un Agente AI.");
            return;
        }
        AgenteAI a = (AgenteAI) activo;
        System.out.println(a.recomendarEstrategia());
    }

    private static void imprimirFicha() {
        if (activo == null) {
            System.out.println("No hay objeto activo. Cree uno primero.");
            return;
        }
        activo.imprimirFicha();
    }

    private static void alternarResumenFicha() {
        if (!esAgente || !(activo instanceof AgenteAI)) {
            System.out.println("El objeto activo no es un Agente AI.");
            return;
        }
        AgenteAI a = (AgenteAI) activo;
        boolean nuevo = !a.isResumirFicha();
        a.setResumirFicha(nuevo);
        System.out.println("Resumen de ficha activado: " + nuevo);
    }

    private static void ejecutarDemostracion() {
        System.out.println("===== DEMOSTRACION: INSTANCIACION, SOBRECARGA Y POLIMORFISMO =====");

        // 1. Instanciacion directa de CreadorDigital probando constructor y setters
        CreadorDigital creadorDemo = new CreadorDigital("@demo", "demo_user", "Demo", "Instagram");
        creadorDemo.setEdad(25);
        creadorDemo.setSegidores(12000);
        creadorDemo.setInteracciones(1000);
        creadorDemo.setTasaenganche(3.5);
        creadorDemo.setResumirFicha(false);

        // 2. Al menos dos AgenteAI con diferentes modelos y configuraciones de costo
        AgenteAI agente1 = new AgenteAI("GPT-4o", 25.0, 5000, "Agente Uno", "Agente Uno", 30,
                "Twitter/X", 80000, 4000, 5.2);
        agente1.setLogin("@agente1");
        AgenteAI agente2 = new AgenteAI("Claude 3.5", 12.0, 3000, "Agente Dos", "Agente Dos", 28,
                "LinkedIn", 30000, 1500, 2.8);
        agente2.setLogin("@agente2");

        // 3. Sobrecarga: imprimirFicha() e imprimirFicha(true) en un AgenteAI
        System.out.println("--- Sobrecarga imprimirFicha() / imprimirFicha(true) ---");
        agente1.imprimirFicha();
        System.out.println("Ahora con imprimirFicha(true):");
        agente1.imprimirFicha(true);

        // 4. Polimorfismo con ArrayList: base e instancias derivadas juntas
        ArrayList<CreadorDigital> lista = new ArrayList<>();
        lista.add(creadorDemo);
        lista.add(agente1);
        lista.add(agente2);

        System.out.println("--- Polimorfismo: recorrido de ArrayList<CreadorDigital> ---");
        for (CreadorDigital c : lista) {
            System.out.println(">>> Tipo real: " + c.getClass().getSimpleName());
            c.imprimirFicha();
            System.out.println("Estrategia: " + c.recomendarEstrategia());
            System.out.println();
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Intente de nuevo.");
            }
        }
    }

    private static long leerLong(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Long.parseLong(linea);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Intente de nuevo.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Double.parseDouble(linea);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Intente de nuevo.");
            }
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package superlab;
/**
 *
 * @author ronald
 */
public class AgenteAI extends CreadorDigital{
private String MotorIA;
private double CostoAPI_mensual;
private long Cantidad_tokens;

    public AgenteAI(String MotorIA, double CostoAPI_mensual, long Cantidad_tokens, String NombreUsuario, String Nombre, int edad, String Plataforma, long segidores, long interacciones, double tasaenganche) {
        super("@" + NombreUsuario, NombreUsuario, Nombre, edad, Plataforma, segidores, interacciones, tasaenganche);
        this.MotorIA = MotorIA;
        this.CostoAPI_mensual = CostoAPI_mensual;
        this.Cantidad_tokens = Cantidad_tokens;
    }

    public AgenteAI(String MotorIA, double CostoAPI_mensual, long Cantidad_tokens, String NombreUsuario, String Nombre, String Plataforma) {
        super("@" + NombreUsuario, NombreUsuario, Nombre, Plataforma);
        this.MotorIA = MotorIA;
        this.CostoAPI_mensual = 0;
        this.Cantidad_tokens = 0;
    }
    
    public String getMotorIA() {
        return MotorIA;
    }

    public void setMotorIA(String MotorIA) {
        this.MotorIA = MotorIA;
    }

    public double getCostoAPI_mensual() {
        return CostoAPI_mensual;
    }

    public void setCostoAPI_mensual(double CostoAPI_mensual ) {
        this.CostoAPI_mensual = CostoAPI_mensual;
    }

    public long getCantidad_tokens() {
        return Cantidad_tokens;
    }

    public void setCantidad_tokens(long Cantidad_tokens) {
        this.Cantidad_tokens = Cantidad_tokens;
    }
    
@Override
public String recomendarEstrategia() {
    if (interacciones == 0) {
        return super.recomendarEstrategia();
    }
    double costoRelativo = CostoAPI_mensual / (interacciones / 1000.0);
    if (costoRelativo > 5.0) {
        return "Alerta de Costos: Optimizar el prompt base o migrar de " + MotorIA + " a un modelo más liviano/destilado.";
    } else {
        return super.recomendarEstrategia() + " [Operación Eficiente en " + MotorIA + "]";
    }
}

// Alias de compatibilidad con la versión anterior (nombre con typo)
public void recomentarEstrategia() {
    System.out.println(recomendarEstrategia());
}

    @Override
    public void imprimirFicha() {
        imprimirFicha(this.resumirFicha);
    }

    // Sobrecarga solicitada para demostrar imprimirFicha() e imprimirFicha(true)
    public void imprimirFicha(boolean resumir) {
        if (!resumir) {
            super.imprimirFicha();
            System.out.println("-----Métricas Operativas de IA------");
            System.out.println("Modelo de la IA: " + MotorIA);
            System.out.println("Costo de token mensual: " + CostoAPI_mensual);
            System.out.println("Los tokens usados/gastados este mes son de: " + Cantidad_tokens);
        } else {
            System.out.println("[AGENTE IA] Handle:" + NombreUsuario + "| Modelo: " + MotorIA
                    + "| Costo/Mes: " + CostoAPI_mensual + "USD | Ratio Engagement: " + tasaenganche + "%");
        }
    }
}



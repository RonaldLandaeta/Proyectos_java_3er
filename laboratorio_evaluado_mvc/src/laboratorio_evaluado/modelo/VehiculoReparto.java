package laboratorio_evaluado.modelo;

public class VehiculoReparto {

    private String codigoTracking;
    private String modelo;
    private double nivelBateria;
    private double kilometrosRecorridos;
    private int paquetesEntregados;
    private double tasaEfectividad;

    public VehiculoReparto(String codigoTracking, String modelo, double nivelBateria,
                           double kilometrosRecorridos, int paquetesEntregados, double tasaEfectividad) {
        this.codigoTracking = codigoTracking;
        this.modelo = modelo;
        this.nivelBateria = nivelBateria;
        this.kilometrosRecorridos = kilometrosRecorridos;
        this.paquetesEntregados = paquetesEntregados;
        this.tasaEfectividad = tasaEfectividad;
    }

    public ReporteDiagnostico generarReporteDiagnostico() {
        if (this.nivelBateria < 20.0 || this.paquetesEntregados == 0) {
            return new ReporteDiagnostico(
                "CRÍTICO",
                "Reserva energética crítica (" + this.nivelBateria + "%) o productividad nula.",
                "Retirar de ruta inmediatamente y enviar a estación de carga rápida."
            );
        } else if (this.tasaEfectividad >= 90.0 && this.nivelBateria >= 50.0) {
            return new ReporteDiagnostico(
                "ÓPTIMO",
                "Unidad de alto desempeño con " + this.tasaEfectividad + "% de efectividad.",
                "Asignar rutas prioritarias de alta densidad."
            );
        } else {
            return new ReporteDiagnostico(
                "ACEPTABLE",
                "Operación estándar dentro de parámetros nominales.",
                "Realizar inspección de rutina y recalibrar sensores de navegación."
            );
        }
    }

    public String getCodigoTracking() {
        return codigoTracking;
    }

    public void setCodigoTracking(String codigoTracking) {
        this.codigoTracking = codigoTracking;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getNivelBateria() {
        return nivelBateria;
    }

    public void setNivelBateria(double nivelBateria) {
        this.nivelBateria = nivelBateria;
    }

    public double getKilometrosRecorridos() {
        return kilometrosRecorridos;
    }

    public void setKilometrosRecorridos(double kilometrosRecorridos) {
        this.kilometrosRecorridos = kilometrosRecorridos;
    }

    public int getPaquetesEntregados() {
        return paquetesEntregados;
    }

    public void setPaquetesEntregados(int paquetesEntregados) {
        this.paquetesEntregados = paquetesEntregados;
    }

    public double getTasaEfectividad() {
        return tasaEfectividad;
    }

    public void setTasaEfectividad(double tasaEfectividad) {
        this.tasaEfectividad = tasaEfectividad;
    }
}

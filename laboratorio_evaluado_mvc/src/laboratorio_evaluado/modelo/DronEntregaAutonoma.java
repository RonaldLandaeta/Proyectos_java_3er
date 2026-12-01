package laboratorio_evaluado.modelo;

public class DronEntregaAutonoma extends VehiculoReparto {

    private String algoritmoNavegacion;
    private double altitudMaxima;
    private double consumoKWhPorKm;
    private ReporteDiagnostico ultimoReporte;

    public DronEntregaAutonoma(String algoritmoNavegacion, double altitudMaxima, double consumoKWhPorKm,
                               String codigoTracking, String modelo, double nivelBateria,
                               double kilometrosRecorridos, int paquetesEntregados, double tasaEfectividad) {
        super(codigoTracking, modelo, nivelBateria, kilometrosRecorridos, paquetesEntregados, tasaEfectividad);
        this.algoritmoNavegacion = algoritmoNavegacion;
        this.altitudMaxima = altitudMaxima;
        this.consumoKWhPorKm = consumoKWhPorKm;
        this.ultimoReporte = generarReporteDiagnostico();
    }

    public double calcularEnergiaConsumida() {
        return getKilometrosRecorridos() * this.consumoKWhPorKm;
    }

    @Override
    public ReporteDiagnostico generarReporteDiagnostico() {
        ReporteDiagnostico base = super.generarReporteDiagnostico();
        double energia = calcularEnergiaConsumida();
        String energiaFmt = String.format("%.2f", energia);

        if (energia > 3.5 || getNivelBateria() < 25.0) {
            return new ReporteDiagnostico(
                "CRÍTICO AÉREO",
                base.getDiagnosticoOperativo() + " Consumo elevado (" + energiaFmt + " kWh) con batería baja.",
                "Limitar misiones a menos de 10 km y recargar celdas LiPo antes del próximo vuelo."
            );
        } else if (this.altitudMaxima > 120.0) {
            return new ReporteDiagnostico(
                "PRECAUCIÓN REGULATORIA",
                base.getDiagnosticoOperativo() + " Altitud (" + this.altitudMaxima + " m) excede techo urbano estándar.",
                "Reconfigurar algoritmo " + this.algoritmoNavegacion + " para mantener techo operativo <= 120 m."
            );
        } else {
            return new ReporteDiagnostico(
                "ÓPTIMO AÉREO",
                base.getDiagnosticoOperativo() + " Telemetría estable (" + energiaFmt + " kWh consumidos).",
                "Dron habilitado para misiones autónomas continuas dentro del radio de 25 km."
            );
        }
    }

    public String getAlgoritmoNavegacion() {
        return algoritmoNavegacion;
    }

    public void setAlgoritmoNavegacion(String algoritmoNavegacion) {
        this.algoritmoNavegacion = algoritmoNavegacion;
    }

    public double getAltitudMaxima() {
        return altitudMaxima;
    }

    public void setAltitudMaxima(double altitudMaxima) {
        this.altitudMaxima = altitudMaxima;
    }

    public double getConsumoKWhPorKm() {
        return consumoKWhPorKm;
    }

    public void setConsumoKWhPorKm(double consumoKWhPorKm) {
        this.consumoKWhPorKm = consumoKWhPorKm;
    }

    public ReporteDiagnostico getUltimoReporte() {
        if (this.ultimoReporte == null) {
            this.ultimoReporte = generarReporteDiagnostico();
        }
        return this.ultimoReporte;
    }

    public void setUltimoReporte(ReporteDiagnostico ultimoReporte) {
        this.ultimoReporte = ultimoReporte;
    }
}

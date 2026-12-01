package laboratorio_evaluado.modelo;

public class ReporteDiagnostico {

    private String nivelEstado;
    private String diagnosticoOperativo;
    private String recomendacionTecnica;

    public ReporteDiagnostico(String nivelEstado, String diagnosticoOperativo, String recomendacionTecnica) {
        this.nivelEstado = nivelEstado;
        this.diagnosticoOperativo = diagnosticoOperativo;
        this.recomendacionTecnica = recomendacionTecnica;
    }

    public String getNivelEstado() {
        return nivelEstado;
    }

    public void setNivelEstado(String nivelEstado) {
        this.nivelEstado = nivelEstado;
    }

    public String getDiagnosticoOperativo() {
        return diagnosticoOperativo;
    }

    public void setDiagnosticoOperativo(String diagnosticoOperativo) {
        this.diagnosticoOperativo = diagnosticoOperativo;
    }

    public String getRecomendacionTecnica() {
        return recomendacionTecnica;
    }

    public void setRecomendacionTecnica(String recomendacionTecnica) {
        this.recomendacionTecnica = recomendacionTecnica;
    }

    public String formatearResumen() {
        return "ESTADO: " + nivelEstado + "\n"
             + "DIAGNÓSTICO: " + diagnosticoOperativo + "\n"
             + "RECOMENDACIÓN: " + recomendacionTecnica;
    }
}

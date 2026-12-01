package laboratorio_evaluado.persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import laboratorio_evaluado.modelo.DronEntregaAutonoma;
import laboratorio_evaluado.modelo.ReporteDiagnostico;

public class RepositorioJsonDrones implements IRepositorioDrones {

    private final String rutaArchivo;

    public RepositorioJsonDrones(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public void guardarTodos(List<DronEntregaAutonoma> drones) throws IOException {
        File archivo = new File(this.rutaArchivo);
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(archivo), StandardCharsets.UTF_8))) {
            writer.write("[\n");
            for (int i = 0; i < drones.size(); i++) {
                DronEntregaAutonoma d = drones.get(i);
                ReporteDiagnostico rep = d.getUltimoReporte();
                writer.write("  {\n");
                writer.write("    \"codigoTracking\": \"" + escaparJson(d.getCodigoTracking()) + "\",\n");
                writer.write("    \"modelo\": \"" + escaparJson(d.getModelo()) + "\",\n");
                writer.write("    \"algoritmoNavegacion\": \"" + escaparJson(d.getAlgoritmoNavegacion()) + "\",\n");
                writer.write("    \"nivelBateria\": " + d.getNivelBateria() + ",\n");
                writer.write("    \"kilometrosRecorridos\": " + d.getKilometrosRecorridos() + ",\n");
                writer.write("    \"paquetesEntregados\": " + d.getPaquetesEntregados() + ",\n");
                writer.write("    \"tasaEfectividad\": " + d.getTasaEfectividad() + ",\n");
                writer.write("    \"altitudMaxima\": " + d.getAltitudMaxima() + ",\n");
                writer.write("    \"consumoKWhPorKm\": " + d.getConsumoKWhPorKm() + ",\n");
                writer.write("    \"nivelEstado\": \"" + escaparJson(rep.getNivelEstado()) + "\",\n");
                writer.write("    \"diagnosticoOperativo\": \"" + escaparJson(rep.getDiagnosticoOperativo()) + "\",\n");
                writer.write("    \"recomendacionTecnica\": \"" + escaparJson(rep.getRecomendacionTecnica()) + "\"\n");
                writer.write("  }" + (i < drones.size() - 1 ? "," : "") + "\n");
            }
            writer.write("]\n");
        }
    }

    @Override
    public List<DronEntregaAutonoma> cargarTodos() throws IOException {
        List<DronEntregaAutonoma> lista = new ArrayList<>();
        File archivo = new File(this.rutaArchivo);
        if (!archivo.exists()) {
            return lista;
        }

        StringBuilder contenido = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                contenido.append(linea).append("\n");
            }
        }

        String json = contenido.toString().trim();
        if (json.isEmpty() || json.equals("[]")) {
            return lista;
        }

        Pattern bloqueObj = Pattern.compile("\\{(.*?)\\}", Pattern.DOTALL);
        Matcher matcherObj = bloqueObj.matcher(json);

        while (matcherObj.find()) {
            String bloque = matcherObj.group(1);
            String tracking = extraerString(bloque, "codigoTracking");
            String modelo = extraerString(bloque, "modelo");
            String algoritmo = extraerString(bloque, "algoritmoNavegacion");
            double bateria = extraerDouble(bloque, "nivelBateria");
            double kms = extraerDouble(bloque, "kilometrosRecorridos");
            int paquetes = (int) extraerDouble(bloque, "paquetesEntregados");
            double efectividad = extraerDouble(bloque, "tasaEfectividad");
            double altitud = extraerDouble(bloque, "altitudMaxima");
            double consumo = extraerDouble(bloque, "consumoKWhPorKm");

            DronEntregaAutonoma dron = new DronEntregaAutonoma(
                algoritmo, altitud, consumo, tracking, modelo, bateria, kms, paquetes, efectividad
            );

            String estado = extraerString(bloque, "nivelEstado");
            String diag = extraerString(bloque, "diagnosticoOperativo");
            String rec = extraerString(bloque, "recomendacionTecnica");
            if (!estado.isEmpty()) {
                dron.setUltimoReporte(new ReporteDiagnostico(estado, diag, rec));
            }
            lista.add(dron);
        }

        return lista;
    }

    private String escaparJson(String texto) {
        if (texto == null) return "";
        return texto.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", " ");
    }

    private String extraerString(String bloque, String clave) {
        Pattern p = Pattern.compile("\"" + clave + "\"\\s*:\\s*\"(.*?)\"");
        Matcher m = p.matcher(bloque);
        return m.find() ? m.group(1).replace("\\\"", "\"") : "";
    }

    private double extraerDouble(String bloque, String clave) {
        Pattern p = Pattern.compile("\"" + clave + "\"\\s*:\\s*([-0-9.]+)");
        Matcher m = p.matcher(bloque);
        if (m.find()) {
            try {
                return Double.parseDouble(m.group(1));
            } catch (NumberFormatException e) {
                return 0.0;
            }
        }
        return 0.0;
    }
}

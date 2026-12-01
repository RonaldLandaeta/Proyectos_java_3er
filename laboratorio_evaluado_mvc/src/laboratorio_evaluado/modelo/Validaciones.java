package laboratorio_evaluado.modelo;

import java.util.regex.Pattern;

public class Validaciones {

    private final String REGEX_TRACKING = "^TRK-[A-Z]{3}-[0-9]{4}$";
    private final String REGEX_SOLO_LETRAS = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s0-9-]+$";

    private final double MIN_KMS = 0.1;
    private final double MAX_KMS = 25.0;
    private final int MIN_PAQUETES = 1;
    private final int MAX_PAQUETES = 10;

    public boolean validarCodigoTracking(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return false;
        }
        return Pattern.matches(this.REGEX_TRACKING, codigo.trim());
    }
    public boolean validarAlgoritmoNavegacion(String algoritmo) {
        if (algoritmo == null) {
            return false;
        }
        String limpio = algoritmo.trim();
        return limpio.matches("^[A-Za-z0-9ÁÉÍÓÚáéíóúÑñ\\-_ ]{3,30}$");
    }

    public boolean validarTextoNoVacio(String texto) {
        return texto != null && !texto.trim().isEmpty() && Pattern.matches(this.REGEX_SOLO_LETRAS, texto.trim());
    }

    public boolean validarKms(double kms) {
        return kms >= this.MIN_KMS && kms <= this.MAX_KMS;
    }

    public boolean validarPaquetes(int paquetes) {
        return paquetes >= this.MIN_PAQUETES && paquetes <= this.MAX_PAQUETES;
    }

    public boolean validarRangoPorcentaje(double valor) {
        return valor >= 0.0 && valor <= 100.0;
    }

    public boolean validarAltitud(double altitud) {
        return altitud >= 10.0 && altitud <= 400.0;
    }

    public boolean validarConsumo(double consumo) {
        return consumo > 0.01 && consumo <= 2.0;
    }

    public double getMinKms() {
        return this.MIN_KMS;
    }

    public double getMaxKms() {
        return this.MAX_KMS;
    }

    public int getMinPaquetes() {
        return this.MIN_PAQUETES;
    }

    public int getMaxPaquetes() {
        return this.MAX_PAQUETES;
    }
}

package laboratorio_evaluado.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import laboratorio_evaluado.modelo.DronEntregaAutonoma;
import laboratorio_evaluado.modelo.ReporteDiagnostico;
import laboratorio_evaluado.modelo.Validaciones;
import laboratorio_evaluado.persistencia.IRepositorioDrones;
import laboratorio_evaluado.vista.VistaGestionDrones;
import laboratorio_evaluado.vista.VistaGestionDrones.Campo;
import laboratorio_evaluado.vista.VistaGestionDrones.TipoMensaje;

public class ControladorDrones {

    private final VistaGestionDrones vista;
    private final Validaciones validaciones;
    private final IRepositorioDrones repositorio;
    private final List<DronEntregaAutonoma> listaDrones;

    public ControladorDrones(VistaGestionDrones vista, Validaciones validaciones, IRepositorioDrones repositorio) {
        this.vista = vista;
        this.validaciones = validaciones;
        this.repositorio = repositorio;
        this.listaDrones = new ArrayList<>();

        registrarEventos();
        cargarDatosDesdeJson(false);
    }

    private void registrarEventos() {
        this.vista.getBtnEvaluarGuardar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                procesarRegistroDron();
            }
        });

        this.vista.getBtnLimpiar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vista.limpiarFormulario();
            }
        });

        this.vista.getBtnGuardarJson().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarDatosEnJson(true);
            }
        });

        this.vista.getBtnCargarJson().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarDatosDesdeJson(true);
            }
        });

        this.vista.getBtnEliminarFila().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarRegistroSeleccionado();
            }
        });

        this.vista.getBtnAgregarAlgoritmo().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarNuevoAlgoritmo();
            }
        });

        this.vista.getTablaHistorial().getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    mostrarDetalleFilaSeleccionada();
                }
            }
        });
    }

    private void agregarNuevoAlgoritmo() {
        vista.limpiarErrores();
        String candidato = vista.solicitarNuevoAlgoritmo();
        if (candidato == null) {
            return; // Usuario canceló el diálogo
        }
        String limpio = candidato.trim();
        if (!validaciones.validarAlgoritmoNavegacion(limpio)) {
            vista.marcarError(Campo.ALGORITMO, "3-30 caracteres alfanuméricos o guiones.");
            vista.mostrarEstado("Algoritmo inválido: usa entre 3 y 30 caracteres (letras, números, '-' o '_').", TipoMensaje.ERROR);
            return;
        }
        if (vista.existeAlgoritmo(limpio)) {
            vista.seleccionarAlgoritmo(limpio);
            vista.mostrarEstado("El algoritmo '" + limpio + "' ya existía y fue seleccionado.", TipoMensaje.INFO);
            return;
        }
        vista.registrarAlgoritmoEnLista(limpio);
        vista.mostrarEstado("Algoritmo '" + limpio + "' agregado y validado correctamente.", TipoMensaje.EXITO);
    }

    private void procesarRegistroDron() {
        vista.limpiarErrores();
        List<Campo> invalidos = new ArrayList<>();

        String tracking = vista.getTracking().trim();
        if (!validaciones.validarCodigoTracking(tracking)) {
            vista.marcarError(Campo.TRACKING, "Usa el formato TRK-AAA-0000.");
            invalidos.add(Campo.TRACKING);
        }

        String modelo = vista.getModelo().trim();
        if (!validaciones.validarTextoNoVacio(modelo)) {
            vista.marcarError(Campo.MODELO, "Ingresa un modelo válido.");
            invalidos.add(Campo.MODELO);
        }

        String algoritmo = vista.getAlgoritmo().trim();
        if (!validaciones.validarAlgoritmoNavegacion(algoritmo)) {
            vista.marcarError(Campo.ALGORITMO, "3-30 caracteres (letras, números, '-' o '_').");
            invalidos.add(Campo.ALGORITMO);
        }

        Double bateria = parsearDecimal(vista.getBateria(), Campo.BATERIA, "Ingresa un número (ej. 85.0).", invalidos);
        if (bateria != null && !validaciones.validarRangoPorcentaje(bateria)) {
            vista.marcarError(Campo.BATERIA, "Debe estar entre 0.0 y 100.0 %.");
            invalidos.add(Campo.BATERIA);
        }

        Double kms = parsearDecimal(vista.getKilometros(), Campo.KILOMETROS, "Ingresa un número (ej. 12.5).", invalidos);
        if (kms != null && !validaciones.validarKms(kms)) {
            vista.marcarError(
                Campo.KILOMETROS,
                "Rango: " + validaciones.getMinKms() + " a " + validaciones.getMaxKms() + " km."
            );
            invalidos.add(Campo.KILOMETROS);
        }

        Integer paquetes = parsearEntero(vista.getPaquetes(), Campo.PAQUETES, "Ingresa un entero (1 a 10).", invalidos);
        if (paquetes != null && !validaciones.validarPaquetes(paquetes)) {
            vista.marcarError(
                Campo.PAQUETES,
                "Rango: " + validaciones.getMinPaquetes() + " a " + validaciones.getMaxPaquetes() + "."
            );
            invalidos.add(Campo.PAQUETES);
        }

        Double efectividad = parsearDecimal(vista.getEfectividad(), Campo.EFECTIVIDAD, "Ingresa un número (ej. 95.0).", invalidos);
        if (efectividad != null && !validaciones.validarRangoPorcentaje(efectividad)) {
            vista.marcarError(Campo.EFECTIVIDAD, "Debe estar entre 0.0 y 100.0 %.");
            invalidos.add(Campo.EFECTIVIDAD);
        }

        Double altitud = parsearDecimal(vista.getAltitud(), Campo.ALTITUD, "Ingresa un número (ej. 110.0).", invalidos);
        if (altitud != null && !validaciones.validarAltitud(altitud)) {
            vista.marcarError(Campo.ALTITUD, "Rango: 10 a 400 m.");
            invalidos.add(Campo.ALTITUD);
        }

        Double consumo = parsearDecimal(vista.getConsumo(), Campo.CONSUMO, "Ingresa un número (ej. 0.22).", invalidos);
        if (consumo != null && !validaciones.validarConsumo(consumo)) {
            vista.marcarError(Campo.CONSUMO, "Rango: 0.02 a 2.0 kWh/km.");
            invalidos.add(Campo.CONSUMO);
        }

        if (!invalidos.isEmpty()) {
            vista.enfocar(invalidos.get(0));
            vista.mostrarEstado(
                "Revisa los campos marcados en rojo antes de continuar.",
                TipoMensaje.ERROR
            );
            return;
        }

        // Si el usuario escribió un algoritmo válido directamente en el combo editable, lo persistimos en la lista
        if (!vista.existeAlgoritmo(algoritmo)) {
            vista.registrarAlgoritmoEnLista(algoritmo);
        }

        DronEntregaAutonoma nuevoDron = new DronEntregaAutonoma(
            algoritmo, altitud, consumo, tracking, modelo,
            bateria, kms, paquetes, efectividad
        );

        ReporteDiagnostico reporte = nuevoDron.generarReporteDiagnostico();
        nuevoDron.setUltimoReporte(reporte);

        listaDrones.add(nuevoDron);
        actualizarTabla();
        vista.seleccionarRegistro(listaDrones.size() - 1);
        guardarDatosEnJson(false);
        vista.mostrarEstado(
            "Registro " + tracking + " guardado · " + reporte.getNivelEstado() + ".",
            TipoMensaje.EXITO
        );
    }

    private void eliminarRegistroSeleccionado() {
        int filaModelo = vista.getFilaSeleccionadaEnModelo();
        if (filaModelo < 0 || filaModelo >= listaDrones.size()) {
            vista.mostrarEstado("Selecciona primero una fila de la bitácora para eliminarla.", TipoMensaje.ERROR);
            return;
        }

        DronEntregaAutonoma eliminado = listaDrones.remove(filaModelo);
        actualizarTabla();
        guardarDatosEnJson(false);

        if (listaDrones.isEmpty()) {
            vista.mostrarDiagnosticoVacio();
        } else {
            vista.seleccionarRegistro(Math.min(filaModelo, listaDrones.size() - 1));
        }

        vista.mostrarEstado(
            "Registro " + eliminado.getCodigoTracking() + " eliminado de la bitácora.",
            TipoMensaje.INFO
        );
    }

    private Double parsearDecimal(String valor, Campo campo, String mensaje, List<Campo> invalidos) {
        if (valor == null || valor.trim().isEmpty()) {
            vista.marcarError(campo, "Este campo es obligatorio.");
            invalidos.add(campo);
            return null;
        }
        try {
            return Double.parseDouble(valor.trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            vista.marcarError(campo, mensaje);
            invalidos.add(campo);
            return null;
        }
    }

    private Integer parsearEntero(String valor, Campo campo, String mensaje, List<Campo> invalidos) {
        if (valor == null || valor.trim().isEmpty()) {
            vista.marcarError(campo, "Este campo es obligatorio.");
            invalidos.add(campo);
            return null;
        }
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException ex) {
            vista.marcarError(campo, mensaje);
            invalidos.add(campo);
            return null;
        }
    }

    private void actualizarTabla() {
        DefaultTableModel modeloTabla = vista.getModeloTabla();
        modeloTabla.setRowCount(0);

        for (DronEntregaAutonoma dron : listaDrones) {
            ReporteDiagnostico reporte = dron.getUltimoReporte();
            if (!vista.existeAlgoritmo(dron.getAlgoritmoNavegacion())) {
                vista.registrarAlgoritmoEnLista(dron.getAlgoritmoNavegacion());
            }
            modeloTabla.addRow(new Object[]{
                dron.getCodigoTracking(),
                dron.getModelo(),
                dron.getAlgoritmoNavegacion(),
                String.format("%.0f%%", dron.getNivelBateria()),
                String.format("%.1f km", dron.getKilometrosRecorridos()),
                dron.getPaquetesEntregados() + " paq.",
                reporte.getNivelEstado(),
                reporte.getRecomendacionTecnica()
            });
        }

        actualizarResumen();
    }

    private void actualizarResumen() {
        int total = listaDrones.size();
        int criticos = 0;
        double sumaBateria = 0.0;

        for (DronEntregaAutonoma dron : listaDrones) {
            String estado = dron.getUltimoReporte().getNivelEstado();
            if (estado != null && estado.toUpperCase().contains("CRÍTICO")) {
                criticos++;
            }
            sumaBateria += dron.getNivelBateria();
        }

        int bateriaMedia = total == 0 ? 0 : (int) Math.round(sumaBateria / total);
        vista.actualizarResumen(total, criticos, bateriaMedia);
    }

    private void mostrarDetalleFilaSeleccionada() {
        int filaModelo = vista.getFilaSeleccionadaEnModelo();
        if (filaModelo >= 0 && filaModelo < listaDrones.size()) {
            vista.actualizarPanelDiagnostico(listaDrones.get(filaModelo));
        }
    }

    private void guardarDatosEnJson(boolean mostrarConfirmacion) {
        try {
            repositorio.guardarTodos(listaDrones);
            if (mostrarConfirmacion) {
                vista.mostrarEstado(
                    "Historial exportado a entregas_drones.json (" + listaDrones.size() + " registros).",
                    TipoMensaje.EXITO
                );
            }
        } catch (IOException ex) {
            vista.mostrarMensajeError("No se pudo guardar el archivo JSON: " + ex.getMessage());
            vista.mostrarEstado("No se pudo guardar el archivo JSON.", TipoMensaje.ERROR);
        }
    }

    private void cargarDatosDesdeJson(boolean mostrarConfirmacion) {
        try {
            List<DronEntregaAutonoma> cargados = repositorio.cargarTodos();
            listaDrones.clear();
            listaDrones.addAll(cargados);
            vista.limpiarErrores();
            actualizarTabla();

            if (listaDrones.isEmpty()) {
                vista.mostrarDiagnosticoVacio();
                vista.mostrarEstado(
                    "No hay registros previos. Completa el formulario para comenzar.",
                    TipoMensaje.INFO
                );
            } else {
                vista.seleccionarRegistro(listaDrones.size() - 1);
                vista.mostrarEstado(
                    (mostrarConfirmacion ? "Historial recargado" : "Datos cargados")
                        + " · " + listaDrones.size() + " registros desde entregas_drones.json.",
                    TipoMensaje.EXITO
                );
            }
        } catch (IOException ex) {
            vista.mostrarMensajeError("Error al leer el archivo JSON: " + ex.getMessage());
            vista.mostrarEstado("No se pudo leer el archivo JSON.", TipoMensaje.ERROR);
        }
    }
}
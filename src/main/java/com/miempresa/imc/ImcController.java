package com.miempresa.imc;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/**
 * Controlador de la vista IMC.
 * Contiene la validación de entradas y la lógica de cálculo/clasificación.
 */
public class ImcController {

    private static final double IMC_BAJO_PESO_MAX = 18.5;
    private static final double IMC_NORMAL_MAX = 25.0;
    private static final double IMC_SOBREPESO_MAX = 30.0;
    private static final double ESTATURA_MAXIMA_METROS = 3.0;

    @FXML
    private TextField txtPeso;

    @FXML
    private TextField txtEstatura;

    @FXML
    private Label lblValorImc;

    @FXML
    private Label lblCategoria;

    @FXML
    private Label lblMensaje;

    @FXML
    private VBox boxResultado;

    @FXML
    private void calcularImc() {
        limpiarEstadosVisuales();

        String pesoTexto = obtenerTexto(txtPeso);
        String estaturaTexto = obtenerTexto(txtEstatura);

        if (pesoTexto.isEmpty() || estaturaTexto.isEmpty()) {
            mostrarError("Por favor, completa los campos de peso y estatura.");
            if (pesoTexto.isEmpty()) {
                marcarCampoInvalido(txtPeso);
            }
            if (estaturaTexto.isEmpty()) {
                marcarCampoInvalido(txtEstatura);
            }
            return;
        }

        Double peso = parsearNumeroPositivo(pesoTexto);
        Double estatura = parsearNumeroPositivo(estaturaTexto);

        if (peso == null) {
            mostrarError("El peso no es válido. Ingresa un número positivo (ejemplo: 70.5).");
            marcarCampoInvalido(txtPeso);
            return;
        }

        if (estatura == null) {
            mostrarError("La estatura no es válida. Ingresa un número en metros (ejemplo: 1.75).");
            marcarCampoInvalido(txtEstatura);
            return;
        }

        if (peso <= 0) {
            mostrarError("El peso debe ser mayor que cero.");
            marcarCampoInvalido(txtPeso);
            return;
        }

        if (estatura <= 0) {
            mostrarError("La estatura debe ser mayor que cero.");
            marcarCampoInvalido(txtEstatura);
            return;
        }

        // Evita un cálculo incorrecto cuando el usuario ingresa centímetros (ej: 175).
        if (estatura > ESTATURA_MAXIMA_METROS) {
            mostrarError("La estatura debe estar en metros (ejemplo: 1.75). Si usaste centímetros, conviértelos a metros.");
            marcarCampoInvalido(txtEstatura);
            return;
        }

        double imc = peso / (estatura * estatura);
        mostrarResultado(imc);
    }

    @FXML
    private void limpiarFormulario() {
        txtPeso.clear();
        txtEstatura.clear();
        lblValorImc.setText("--");
        lblCategoria.setText("Ingresa tus datos para ver el resultado.");
        lblMensaje.setText("");
        limpiarEstadosVisuales();
        txtPeso.requestFocus();
    }

    private String obtenerTexto(TextField campo) {
        return campo.getText() == null ? "" : campo.getText().trim();
    }

    /**
     * Convierte texto a número aceptando punto o coma como separador decimal.
     * Devuelve null si el formato no es válido.
     */
    private Double parsearNumeroPositivo(String texto) {
        String normalizado = texto.replace(',', '.');

        // Acepta enteros o decimales positivos (ej: 70, 70.5, 1.75).
        if (!normalizado.matches("\\d+(\\.\\d+)?")) {
            return null;
        }

        try {
            return Double.parseDouble(normalizado);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private void mostrarResultado(double imc) {
        DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance(Locale.forLanguageTag("es-ES"));
        DecimalFormat formato = new DecimalFormat("#0.00", symbols);
        lblValorImc.setText(formato.format(imc));

        String categoria;
        String claseEstado;

        // Clasificación estándar de IMC para adultos.
        if (imc < IMC_BAJO_PESO_MAX) {
            categoria = "Bajo peso";
            claseEstado = "estado-bajo-peso";
        } else if (imc < IMC_NORMAL_MAX) {
            categoria = "Peso normal";
            claseEstado = "estado-normal";
        } else if (imc < IMC_SOBREPESO_MAX) {
            categoria = "Sobrepeso";
            claseEstado = "estado-sobrepeso";
        } else {
            categoria = "Obesidad";
            claseEstado = "estado-obesidad";
        }

        lblCategoria.setText("Categoría: " + categoria);
        aplicarClaseEstado(claseEstado);

        lblMensaje.setText("Cálculo realizado correctamente.");
        lblMensaje.getStyleClass().add("success");
    }

    private void mostrarError(String mensaje) {
        lblValorImc.setText("--");
        lblCategoria.setText("No se pudo calcular el IMC.");
        lblMensaje.setText(mensaje);
        lblMensaje.getStyleClass().add("error");
    }

    private void aplicarClaseEstado(String claseEstado) {
        boxResultado.getStyleClass().add(claseEstado);
        lblCategoria.getStyleClass().add(claseEstado);
    }

    private void marcarCampoInvalido(TextField campo) {
        if (campo != null && !campo.getStyleClass().contains("field-error")) {
            campo.getStyleClass().add("field-error");
        }
    }

    private void limpiarEstadosVisuales() {
        boxResultado.getStyleClass().removeAll(
                "estado-bajo-peso",
                "estado-normal",
                "estado-sobrepeso",
                "estado-obesidad"
        );

        lblCategoria.getStyleClass().removeAll(
                "estado-bajo-peso",
                "estado-normal",
                "estado-sobrepeso",
                "estado-obesidad"
        );

        lblMensaje.getStyleClass().removeAll("error", "success");

        txtPeso.getStyleClass().removeAll("field-error");
        txtEstatura.getStyleClass().removeAll("field-error");
    }
}

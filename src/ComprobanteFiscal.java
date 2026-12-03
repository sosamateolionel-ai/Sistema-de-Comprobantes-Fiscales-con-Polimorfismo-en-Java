import java.time.LocalDate;

public abstract class ComprobanteFiscal {
    private final String numeroComprobante;
    private final LocalDate fechaEmision;
    protected double ultimoImporteCalculado;

    protected ComprobanteFiscal(String numeroComprobante, LocalDate fechaEmision) {
        if (numeroComprobante == null || numeroComprobante.isBlank()) {
            throw new IllegalArgumentException("El número de comprobante no puede estar vacío.");
        }
        this.numeroComprobante = numeroComprobante;
        this.fechaEmision = (fechaEmision != null) ? fechaEmision : LocalDate.now();
    }

    public String getNumeroComprobante() {
        return numeroComprobante;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public double getUltimoImporteCalculado() {
        return ultimoImporteCalculado;
    }

    protected void validarMontoNeto(double montoNeto) {
        if (montoNeto <= 0) {
            throw new IllegalArgumentException("El monto neto debe ser mayor a 0.");
        }
    }

    public abstract void emitirComprobante(double montoNeto);

    public abstract String getTipoComprobante();
}
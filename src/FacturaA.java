import java.time.LocalDate;

public class FacturaA extends ComprobanteFiscal {
    private static final double ALICUOTA_IVA = 0.21;
    private static final double PORCENTAJE_RETENCION = 0.03;

    public FacturaA(String numeroComprobante, LocalDate fechaEmision) {
        super(numeroComprobante, fechaEmision);
    }

    @Override
    public void emitirComprobante(double montoNeto) {
        validarMontoNeto(montoNeto);
        double iva = montoNeto * ALICUOTA_IVA;
        double retencion = montoNeto * PORCENTAJE_RETENCION;
        double total = montoNeto + iva + retencion;
        this.ultimoImporteCalculado = total;

        System.out.printf("[FACTURA A - %s | %s] Neto: $%.2f | IVA (21%%): $%.2f | Retención (3%%): $%.2f | TOTAL: $%.2f%n",
                getNumeroComprobante(), getFechaEmision(), montoNeto, iva, retencion, total);
    }

    @Override
    public String getTipoComprobante() {
        return "Factura Tipo A";
    }
}
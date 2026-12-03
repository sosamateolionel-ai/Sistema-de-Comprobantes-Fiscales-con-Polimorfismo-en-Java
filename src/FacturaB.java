import java.time.LocalDate;

public class FacturaB extends ComprobanteFiscal {
    private static final double ALICUOTA_IVA = 0.21;

    public FacturaB(String numeroComprobante, LocalDate fechaEmision) {
        super(numeroComprobante, fechaEmision);
    }

    @Override
    public void emitirComprobante(double montoNeto) {
        validarMontoNeto(montoNeto);
        double iva = montoNeto * ALICUOTA_IVA;
        double totalFinal = montoNeto + iva;
        this.ultimoImporteCalculado = totalFinal;

        System.out.printf("[FACTURA B - %s | %s] Base: $%.2f | IVA Incluido (21%%): $%.2f | TOTAL FINAL: $%.2f%n",
                getNumeroComprobante(), getFechaEmision(), montoNeto, iva, totalFinal);
    }

    @Override
    public String getTipoComprobante() {
        return "Factura Tipo B";
    }
}
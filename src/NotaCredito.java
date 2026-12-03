import java.time.LocalDate;

public class NotaCredito extends ComprobanteFiscal {
    private static final double ALICUOTA_IVA = 0.21;

    public NotaCredito(String numeroComprobante, LocalDate fechaEmision) {
        super(numeroComprobante, fechaEmision);
    }

    @Override
    public void emitirComprobante(double montoNeto) {
        validarMontoNeto(montoNeto);
        double ivaRevertido = montoNeto * ALICUOTA_IVA;
        double creditoTotal = -(montoNeto + ivaRevertido);
        this.ultimoImporteCalculado = creditoTotal;

        System.out.printf("[NOTA CRÉDITO - %s | %s] Neto Ajustado: -$%.2f | IVA Revertido (21%%): -$%.2f | AJUSTE TOTAL: $%.2f%n",
                getNumeroComprobante(), getFechaEmision(), montoNeto, ivaRevertido, creditoTotal);
    }

    @Override
    public String getTipoComprobante() {
        return "Nota de Crédito";
    }
}
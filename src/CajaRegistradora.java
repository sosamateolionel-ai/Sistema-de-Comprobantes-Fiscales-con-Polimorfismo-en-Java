import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CajaRegistradora {
    private final List<ComprobanteFiscal> comprobantes = new ArrayList<>();

    public void agregarComprobante(ComprobanteFiscal comprobante) {
        if (comprobante == null) {
            throw new IllegalArgumentException("El comprobante no puede ser nulo.");
        }
        comprobantes.add(comprobante);
    }

    public List<ComprobanteFiscal> getComprobantes() {
        return Collections.unmodifiableList(comprobantes);
    }

    public void emitirMasivamente(double montoNeto) {
        System.out.printf("%n=== Emisión Masiva de Comprobantes (Monto Neto Base: $%.2f) ===%n", montoNeto);
        for (ComprobanteFiscal comprobante : comprobantes) {
            comprobante.emitirComprobante(montoNeto);
        }
    }

    public double calcularBalanceNetoEmitido() {
        double suma = 0.0;
        for (ComprobanteFiscal comprobante : comprobantes) {
            suma += comprobante.getUltimoImporteCalculado();
        }
        return suma;
    }
}
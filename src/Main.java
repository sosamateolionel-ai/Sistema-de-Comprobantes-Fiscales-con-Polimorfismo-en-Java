import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        CajaRegistradora caja = new CajaRegistradora();
        LocalDate hoy = LocalDate.now();

        caja.agregarComprobante(new FacturaA("FA-0001-00000101", hoy));
        caja.agregarComprobante(new FacturaB("FB-0001-00000204", hoy));
        caja.agregarComprobante(new NotaCredito("NC-0001-00000015", hoy));

        double ventaBase = 10000.0;
        caja.emitirMasivamente(ventaBase);

        System.out.printf("%nBalance acumulado en última emisión: $%.2f%n",
                caja.calcularBalanceNetoEmitido());
    }
}
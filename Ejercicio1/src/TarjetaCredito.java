
public class TarjetaCredito implements PagoConDescuento {

    @Override
    public double aplicarDescuento(double monto) {
        return monto * 0.90;
            }

    @Override
    public void procesarPago(double monto) {
        System.out.println("10% de descuento pagando con tarjeta de credito. Tu total es: $ " + monto);
    }
    
}

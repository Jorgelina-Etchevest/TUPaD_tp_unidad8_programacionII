
public class Ejercicio1 {

    public static void main(String[] args) {
        Cliente cliente = new Cliente("Jorgelina Etchevest");
        Pedido pedido = new Pedido(cliente);
        
        Producto producto1 = new Producto("Mochila de montania", 1000.0);
        Producto producto2 = new Producto("Zapatillas",200.0);
        
        pedido.agregarProducto(producto1);
        pedido.agregarProducto(producto2);
        
        double total = pedido.calcularTotal();
        System.out.println("Total del pedido: $" + total);
        
        TarjetaCredito tarjeta = new TarjetaCredito();
        double conDescuento = tarjeta.aplicarDescuento(total);
        tarjeta.procesarPago(conDescuento); 
        
    }
    
}

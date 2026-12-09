package aplicacion;
import pedidos.PresupuestoPedido;
public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PresupuestoPedido pedido = new PresupuestoPedido();
		double subtotal = pedido.calcularSubtotal(12.50, 4);
		double descuento = pedido.calcularDescuento(subtotal, 10.0);
		double total = pedido.calcularTotal(subtotal, descuento);
		System.out.println("Subtotal: " + subtotal);
		System.out.println("Descuento: " + descuento);
		System.out.println("Total: " + total);
	}

}

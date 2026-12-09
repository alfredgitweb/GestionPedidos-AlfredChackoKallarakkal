package pedidos;

public class PresupuestoPedido {
	// AÑADE calcularSubtotal(double precioUnitario, int unidades)
	public double calcularSubtotal(double precioUnitario, int unidades) {
		return precioUnitario * unidades;
	}
	
	public double calcularDescuento(double subtotal, double porcentaje) {
		double descuento = subtotal*(porcentaje/100);
		return descuento;
	}
	
	public double calcularTotal(double subtotal, double descuento) {
		return subtotal - descuento;
	}

}

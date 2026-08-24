public class PedidoComida extends Pedido {

    public PedidoComida(String idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    @Override
    public int calcularTiempoEntrega() {
        return (int) (15 + (2 * distanciaKm));
    }

    @Override
    public void mostrarResumen() {
        System.out.println("PedidoComida #" + idPedido);
        super.mostrarResumen();
    }
}
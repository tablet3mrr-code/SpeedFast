public class PedidoEncomienda extends Pedido {

    public PedidoEncomienda(String idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    @Override
    public int calcularTiempoEntrega() {
        return (int) Math.round(20 + (1.5 * distanciaKm));
    }

    @Override
    public void mostrarResumen() {
        System.out.println("PedidoEncomienda #" + idPedido);
        super.mostrarResumen();
    }
}

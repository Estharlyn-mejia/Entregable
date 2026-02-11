package Entregable;

public class Pedido {

    public enum EstadoPedido{
        CONFIRMADO, CANCELADO, BORRADOR
    }

    private int id;
    private Cliente cliente;
    private EstadoPedido estado;
    private DetallePedido[] detalle;
    private int totalProducto;

    public Pedido(int id, Cliente cliente){
        this.id = id;
        this.cliente = cliente;
        this.estado = EstadoPedido.BORRADOR;
        this.detalle = new DetallePedido[30];
        this.totalProducto = 0;
    }

    public int getId(){
        return id;
    }

    public Cliente getCliente(){
        return cliente;
    }

    public EstadoPedido getEstado(){
        return estado;
    }

    public void agregarProductos(Producto producto, int cantidad){
        if(estado != EstadoPedido.BORRADOR){
            System.out.println("No está en estado borrador");
            return;
        }

        if(totalProducto < detalle.length){
            detalle[totalProducto] = new DetallePedido(producto, cantidad);
            totalProducto++;
        }
    }

    private double calcularSubtotal(){
        double subtotal = 0;

        for(int i = 0; i < totalProducto; i++){
            subtotal += detalle[i].calcularSubtotal();
        }

        return subtotal;
    }

    public double getSubtotal(){
        return calcularSubtotal();
    }

    public double getDescuento(){
        double subtotal = calcularSubtotal();
        return cliente.calcularDescuento(subtotal);
    }

    public double calcularTotalFinal(){
        return getSubtotal() - getDescuento();
    }

    public DetallePedido[] getDetalles(){
        return detalle;
    }

    public int getTotalDetalles(){
        return totalProducto;
    }

    public void confirmarPedido(){
        estado = EstadoPedido.CONFIRMADO;
    }

    public void cancelarPedido(){
        estado = EstadoPedido.CANCELADO;
    }
}


package Entregable;

import java.util.List;
import java.util.ArrayList;

public class Pedido {

    public enum EstadoPedido{
        CONFIRMADO, CANCELADO, BORRADOR, PROCESANDO
    }

    private int id;
    private Cliente cliente;
    private EstadoPedido estado;
    private List<DetallePedido> detalles;

    public Pedido(int id, Cliente cliente){
        this.id = id;
        this.cliente = cliente;
        this.estado = EstadoPedido.BORRADOR;
        this.detalles = new ArrayList<>();
    }

    public void setEstado(EstadoPedido estado){
        this.estado = estado;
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

    public void agregarProductos(Producto producto, int cantidad)throws PedidoIvalidoException{
        if(estado != EstadoPedido.BORRADOR){
            throw new PedidoIvalidoException("El pedido no esta en Borrador...");
        }
        detalles.add(new DetallePedido(producto, cantidad));
        
    }

    private double calcularSubtotal(){
        double subtotal = 0;

        for(DetallePedido d: detalles){
            subtotal += d.calcularSubtotal();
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

    public void confirmarPedido()throws PedidoIvalidoException{
        if(detalles.isEmpty()){
            throw new PedidoIvalidoException("No se puede confirmar un pedido vacio...");
        }
        estado = EstadoPedido.CONFIRMADO;
    }

    public void cancelarPedido(){
        estado = EstadoPedido.CANCELADO;
    }

    public List<DetallePedido> getDetalles(){
        return detalles;
    }

    public int getTotalDetalles(){
        return detalles.size();
    }
}


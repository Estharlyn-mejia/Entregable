package Entregable;

public class DetallePedido {

    private Producto producto;
    private int cantidad;
    private double precioUnitario;

    public DetallePedido(Producto producto, int cantidad){

        if(cantidad <= 0){
            throw new IllegalArgumentException("Cantidad debe ser mayor que 0");
        }

        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.getPrecio();
    }

    public Producto getProducto(){
        return producto;
    }

    public int getCantidad(){
        return cantidad;
    }

    public double getPrecioUnitario(){
        return precioUnitario;
    }

    public double calcularSubtotal(){
        return cantidad * precioUnitario;
    }
}


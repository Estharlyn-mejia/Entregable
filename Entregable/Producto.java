package Entregable;

public class Producto {
    private int id;
    private int stock;
    private String nombre;
    private double precio;

    public Producto(int id, String nombre, double precio, int stock){
        this.id = id;
        this.nombre = nombre;

        if(precio <= 0){
            throw new IllegalArgumentException("Precio debe ser mayor a 0");
        }
        this.precio = precio;

        if(stock < 0){
            throw new IllegalArgumentException("Stock no puede ser negativo");
        }
        this.stock = stock;
    }

    public int getId(){
        return id;
    }

    public String getNombre(){
        return nombre;
    }

    public double getPrecio(){
        return precio;
    }

    public int getStock(){
        return stock;
    }

    public void restarStock(int cantidad){
        if(cantidad > stock){
            System.out.println("No hay suficiente stock");
            return;
        }
        stock -= cantidad;
    }

    public void sumarStock(int cantidad){
        if(cantidad <= 0){
            System.out.println("Cantidad debe ser mayor que 0");
            return;
        }
        stock += cantidad;
    }
}

package Entregable;

public class ClienteRegular extends Cliente {

    public ClienteRegular(int id, String nombre){
        super(id, nombre);
    }

    @Override
    public double calcularDescuento(double montoBruto){
        return 0;
    }
}

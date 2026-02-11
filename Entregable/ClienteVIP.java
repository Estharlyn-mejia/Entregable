package Entregable;

public class ClienteVIP extends Cliente {

    private double descuentoPorcentaje = 0.20;

    public ClienteVIP(int id, String nombre){
        super(id, nombre);
    }

    @Override
    public double calcularDescuento(double montoBruto){
        return montoBruto * descuentoPorcentaje;
    }
}

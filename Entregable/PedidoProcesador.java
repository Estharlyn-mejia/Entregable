package Entregable;

public class PedidoProcesador extends Thread{
    
    private PedidoSistema sistema;
    private Boolean activo = true;
    private int procesando = 0;

    public PedidoProcesador(PedidoSistema sistema){
        this.sistema = sistema;
        setPriority(Thread.MAX_PRIORITY + 1);
    }

    public void detener(){
        activo = false;
    }

    public int getProcesando(){
        return procesando;
    }

    @Override
    public void run(){
        while(activo){
            try{
                synchronized(sistema){
                    for(Pedido pedido : sistema.getPedidos()){
                        if(pedido.getEstado() == Pedido.EstadoPedido.CONFIRMADO){
                            procesando++;
                            System.out.println("Procesando pedido " + pedido.getId() + "...");
                            Thread.sleep(3000);
                            pedido.setEstado(Pedido.EstadoPedido.PROCESANDO);
                            sistema.guardarPedido();
                            sistema.guardarProducto();
                            procesando--;
                        }
                    }
                }
                Thread.sleep(2000);
            }catch(Exception e){
                System.out.println("Error en el procesador: " + e.getMessage());
            }
        }
    }
}

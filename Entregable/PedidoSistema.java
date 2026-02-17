package Entregable;

import java.util.List;
import java.util.ArrayList;
public class PedidoSistema {
    private List<Producto> productos;
    private List<Cliente> clientes;
    private List<Pedido> pedidos;
    

    public PedidoSistema( ){
        productos = new ArrayList<>();
        clientes = new ArrayList<>();
        pedidos = new ArrayList<>();
    }

    public Producto buscarProductoId(int id)throws ProductoNoEncontradoException{
        for(Producto p: productos){
            if(p.getId() == id){
            return p;
            }
        }
        throw new ProductoNoEncontradoException("No se encontro el producto");
    }
    
    public void agregarProdcuto(int id, String nombre, double precio, int stock){
        for(Producto p: productos){
            if(p.getId() == id){
                System.out.println("Ya existe un producto con este ID...");
                return;
            }
        }
        productos.add(new Producto(id, nombre, precio, stock));
    }
    
    public Cliente buscarClienteId(int id){
        for(Cliente c: clientes){
            if(c.getId() == id){
                return c;
            }
        }
        return null;
    }
    
    public void agregarCliente(int id, String nombre){
        for(Cliente c: clientes){
            if(c.getId() == id){
                System.out.println("Ya existe un producto con ese ID");
                return;
            }
        }
        clientes.add(new ClienteRegular(id, nombre));
    }
    
    public void agregarClienteVIP(int id, String nombre){
        for(Cliente c: clientes){
            if(c.getId() == id){
                System.out.println("Ya existe un cliente con ese ID");
                return;
            }
        }
        clientes.add(new ClienteVIP(id, nombre));
    }
    
    public Pedido buscarPedidoId(int id){
        for(Pedido p: pedidos){
            if(p.getId() == id){
                return p;
            }
        }
        return null;
    }

    public void agregarPedido(int idPedido, int idCliente)throws PedidoIvalidoException{
        if(buscarPedidoId(idPedido) != null){
            throw new PedidoIvalidoException ("YA hay un pedido con ese ID.");
        }

        Cliente cliente = buscarClienteId(idCliente);

        if(cliente == null){
            throw new PedidoIvalidoException("Cliente no contrado. ");
        }

        pedidos.add(new Pedido(idCliente, cliente));
    }

    public void agregarProductoPedido(int idPedido, int idProducto, int catidad)throws ProductoNoEncontradoException, StockInsuficienteException, PedidoIvalidoException{
        Pedido pedido = buscarPedidoId(idPedido);

        if(pedido == null){
            throw new PedidoIvalidoException("No existe el pedido.");
        }

        Producto producto = buscarProductoId(idProducto);

        if(producto.getStock() < catidad){
            throw new StockInsuficienteException("No hay suficientes unidades.");
        }

        pedido.agregarProductos(producto, catidad);
    }

    public void verificarPedido(int idPedido)throws PedidoIvalidoException{
        Pedido pedido = buscarPedidoId(idPedido);

        if(pedido == null){
            throw new PedidoIvalidoException("No existe el podido");
        }

        if(pedido.getEstado() != Pedido.EstadoPedido.BORRADOR){
            throw new PedidoIvalidoException("El pedido no esta en estado borrador. ");
        }

        if(pedido.getTotalDetalles() == 0){
            throw new PedidoIvalidoException("Falta el producto para confirmar");
        }

        for(DetallePedido d: pedido.getDetalles()){
            Producto producto = d.getProducto();
            producto.restarStock(d.getCantidad());
        }

        pedido.confirmarPedido();
    }

    public void cancelarPedido(int idPedido) {

        Pedido pedido = buscarPedidoId(idPedido);

        if (pedido == null) {
            System.out.println("No existe el pedido");
            return;
        }

        if (pedido.getEstado() == Pedido.EstadoPedido.CONFIRMADO) {

            for (DetallePedido d: pedido.getDetalles()) {
                Producto producto = d.getProducto();
                producto.sumarStock(d.getCantidad());
            }
        }
        pedido.cancelarPedido();
    }

    public void ListaProducto(){
        if(productos.isEmpty()){
            System.out.println("Aun no se registran Productos");
            return;
        }

        for(Producto p: productos){
            System.out.println("ID: " + p.getId() + "\t| Nombre: "+ p.getNombre()+ "\t| Precio: "+ p.getPrecio()+ "\t| Stock: "+ p.getStock());
        }
    }

    public void ListaPedido(){
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }

        for(Pedido p: pedidos){
            System.out.println("ID pedido: "+ p.getId()+ "\t| Cliente: " + p.getCliente().getNombre() + "\t| Estado: "+ p.getEstado() + "\t| Total: "+ p.calcularTotalFinal());
        }
    }

    public void verDetallePedido(int idPedido){
        Pedido pedido = buscarPedidoId(idPedido);

        if(pedido == null){
            System.out.println("Pedido no encontrado");
            return;
        }

        System.out.println("Pedido Id: " + pedido.getId());
        System.out.println("Cliente: " + pedido.getCliente().getNombre());
        System.out.println("Estado: " + pedido.getEstado());
        System.out.println("\tDetalles  ");

        for(DetallePedido detalle: pedido.getDetalles()){
            System.out.println("Producto: " + detalle.getProducto().getNombre() + "\t| Cantidad: " + detalle.getCantidad() + "\t| Precio Unitario: " + detalle.getPrecioUnitario() + "\t| Subtotal: " + detalle.calcularSubtotal());
        }

        System.out.println("Subtotal: " + pedido.getSubtotal());
        System.out.println("Descuento: " + pedido.getDescuento());
        System.out.println("Total Final: " + pedido.calcularTotalFinal());
    }
}

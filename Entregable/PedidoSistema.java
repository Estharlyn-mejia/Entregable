package Entregable;

public class PedidoSistema {
    private Producto[] productos;
    private Cliente[] clientes;
    private Pedido[] pedidos;
    private int totalProducto;
    private int totalCliente;
    private int totalPedido;

    public PedidoSistema(int productoAlmacenar, int clientesAlmacenar, int PedidosAlmacenar ){
        productos = new Producto[productoAlmacenar];
        clientes = new Cliente[clientesAlmacenar];
        pedidos = new Pedido[PedidosAlmacenar];
        totalProducto = 0;
        totalCliente = 0;
        totalPedido = 0;
    }

    public Producto buscarProductoId(int id){
        for(int i = 0; i < totalProducto; i++){
            if(productos[i].getId() == id){
                return productos[i];
            }
        }
        return null;
    }
    
    public void agregarProdcuto(int id, String nombre, double precio, int stock){
        if(buscarProductoId(id) != null){
            System.out.println("YA hay un producto con ese ID.");
        }
        if(totalProducto < productos.length){
            productos[totalProducto] = new Producto(id, nombre, precio, stock);
            totalProducto++;
        }
    }
    
    public Cliente buscarClienteId(int id){
        for(int i = 0; i < totalCliente; i++){
            if(clientes[i].getId() == id){
                return clientes[i];
            }
        }
        return null;
    }
    
    public void agregarCliente(int id, String nombre){
        if(buscarClienteId(id) != null){
            System.out.println("YA hay un cliente con ese ID.");
        }
        if(totalCliente < clientes.length){
            clientes[totalCliente] = new ClienteRegular(id, nombre);
            totalCliente++;
        }
    }
    
    public void agregarClienteVIP(int id, String nombre){
        if(buscarClienteId(id) != null){
            System.out.println("YA hay un clienteVIP con ese ID.");
        }
        if(totalCliente < clientes.length){
            clientes[totalCliente] = new ClienteVIP(id, nombre);
            totalCliente++;
        }
    }
    
    public Pedido buscarPedidoId(int id){
        for(int i = 0; i < totalPedido; i++){
            if(pedidos[i].getId() == id){
                return pedidos[i];
            }
        }
        return null;
    }

    public void agregarPedido(int idPedido, int idCliente){
        if(buscarPedidoId(idPedido) != null){
            System.out.println("YA hay un pedido con ese ID.");
        }

        Cliente cliente = buscarClienteId(idCliente);

        if(cliente == null){
            System.out.println("Cliente no contrado. ");
        }

        if(totalPedido < pedidos.length){
            pedidos[totalPedido] = new Pedido(idPedido, cliente);
            totalPedido++;
        }
    }

    public void agregarProductoPedido(int idPedido, int idProducto, int catidad){
        Pedido pedido = buscarPedidoId(idPedido);

        if(pedido == null){
            System.out.println("No existe el pedido.");
        }

        Producto producto = buscarProductoId(idProducto);
        if(producto == null){
            System.out.println("No existe el producto. ");
            return;
        }

        if(producto.getStock() < catidad){
            System.out.println("No hay suficientes unidades.");
        }

        pedido.agregarProductos(producto, catidad);
    }

    public void verificarPedido(int idPedido){
        Pedido pedido = buscarPedidoId(idPedido);

        if(pedido == null){
            System.out.println("No existe el podido");
            return;
        }

        if(pedido.getEstado() != Pedido.EstadoPedido.BORRADOR){
            System.out.println("El pedido no esta en estado borrador. ");
        }

        if(pedido.getTotalDetalles() == 0){
            System.out.println("Falta el producto para confirmar");
        }

        for(int i = 0; i < pedido.getTotalDetalles(); i++){
            DetallePedido detalle = pedido.getDetalles()[i];

            Producto producto = detalle.getProducto();
            int cantidad = detalle.getCantidad();

            producto.restarStock(cantidad);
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

            for (int i = 0; i < pedido.getTotalDetalles(); i++) {

                DetallePedido detalle = pedido.getDetalles()[i];

                Producto producto = detalle.getProducto();
                int cantidad = detalle.getCantidad();

                producto.sumarStock(cantidad);
            }
        }
        pedido.cancelarPedido();
    }

    public void ListaProducto(){
        if(totalProducto == 0){
            System.out.println("Aun no se registran Productos");
        }

        for(int i = 0; i < totalProducto; i++){
            Producto pro = productos[i];

            System.out.println("ID: " + pro.getId() + "\t| Nombre: "+ pro.getNombre()+ "\t| Precio: "+ pro.getPrecio()+ "\t| Stock: "+ pro.getStock());
        }
    }

    public void ListaPedido(){
        if (totalPedido == 0) {
            System.out.println("No hay pedidos registrados.");
            return;
        }

        for(int i = 0; i < totalPedido; i++){
            Pedido p = pedidos[i];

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

        for(int i = 0; i < pedido.getTotalDetalles(); i++){
            DetallePedido detalle = pedido.getDetalles()[i];

            System.out.println("Producto: " + detalle.getProducto().getNombre() + "\t| Cantidad: " + detalle.getCantidad() + "\t| Precio Unitario: " + detalle.getPrecioUnitario() + "\t| Subtotal: " + detalle.calcularSubtotal());
        }

        System.out.println("Subtotal: " + pedido.getSubtotal());
        System.out.println("Descuento: " + pedido.getDescuento());
        System.out.println("Total Final: " + pedido.calcularTotalFinal());
    }
}

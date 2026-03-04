package Entregable;

import java.util.List;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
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

    public synchronized List<Pedido> getPedidos(){
        return pedidos;
    }


    public synchronized void agregarProducto( int id, String nombre, double precio, int stock){
        productos.add(new Producto(id, nombre, precio, stock));
        guardarProducto();
    }   

    public Producto buscarProductoId(int id)throws ProductoNoEncontradoException{
        for(Producto p: productos){
            if(p.getId() == id){
            return p;
            }
        }
        throw new ProductoNoEncontradoException("No se encontro el producto");
    }

    public synchronized void guardarCliente(){
        try(PrintWriter dos = new PrintWriter(new FileOutputStream("Cliente.dat"))){

            for(Cliente c: clientes){
                dos.println(c.getId() + "|" + c.getNombre() + "|" + (c instanceof ClienteVIP));
            }
        }catch(Exception e){
            System.out.println("Error al guardar el cliente: " + e.getMessage());
        }
    }
    
    public synchronized void guardarProducto(){
    try(PrintWriter pw = new PrintWriter(new FileOutputStream("Producto.txt"))){

        for(Producto p: productos){
            pw.println(p.getId() + "|" 
                    + p.getNombre() + "|" 
                    + p.getPrecio() + "|" 
                    + p.getStock());
        }

    }catch(Exception e){
        System.out.println("Error al guardar el producto: " + e.getMessage());
    }
}

    public synchronized void cargarClientes(){
        clientes.clear();

        try(DataInputStream dis =
            new DataInputStream(new FileInputStream("Cliente.dat"))){

            while(true){
                int id = dis.readInt();
                String nombre = dis.readUTF();
                boolean esVIP = dis.readBoolean();

                if(esVIP)
                    clientes.add(new ClienteVIP(id,nombre));
                else
                    clientes.add(new ClienteRegular(id,nombre));
            }

        } catch(EOFException e){
            System.out.println("Clientes cargados correctamente.");
        } catch(IOException e){
            System.out.println("No se pudo cargar clientes.");
        }
    }

    public synchronized void guardarPedido(){
        try(PrintWriter pw = new PrintWriter(new FileOutputStream("Pedido.dat"))){

            for(Pedido p: pedidos){
                pw.println(p.getId() + "| " + p.getCliente().getId() + "| " + p.getEstado() + "| " + p.calcularTotalFinal());
            }
        }catch(Exception e){
            System.out.println("Error al guardar el pedido: " + e.getMessage());
        }
    }

    public synchronized void generarReporte(){
        try(PrintWriter pw = new PrintWriter(new FileOutputStream("Pedido.txt"))){

            pw.println("REPORTE DEL SISTEMA");
            pw.println("Fecha: " + LocalDate.now());
            pw.println("Total de productos: " + productos.size());
            pw.println("Total de clientes: " + clientes.size());

            long confirmados = pedidos.stream().filter(p -> p.getEstado() == Pedido.EstadoPedido.CONFIRMADO).count();

            long pro = pedidos.stream().filter(p -> p.getEstado() == Pedido.EstadoPedido.PROCESANDO).count();
            pw.println("Pedidos confirmados: " + confirmados);
            pw.println("Procesados: "+ pro);
        }catch(IOException e){
            System.out.println("Error al generar el reporte: " + e.getMessage());
        }
    }
    
    public Cliente buscarClienteId(int id){
        for(Cliente c: clientes){
            if(c.getId() == id){
                return c;
            }
        }
        return null;
    }
    
    public synchronized void agregarCliente(int id, String nombre){
        clientes.add(new ClienteRegular(id, nombre));
        guardarCliente();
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

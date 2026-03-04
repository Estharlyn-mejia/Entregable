package Entregable;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        PedidoSistema ejecutar = new PedidoSistema();
        
        int opcion;

        do{
            System.out.println("\n\t ---Sistema de gestion de pedido---");
            System.out.println("1. Registrar producto");
            System.out.println("2. Registrar cliente");
            System.out.println("3. Crear pedido");
            System.out.println("4. Agregar producto a pedido");
            System.out.println("5. Ver detalle de pedido");
            System.out.println("6. Listar productos");
            System.out.println("7. Listar pedidos");
            System.out.println("8. Cambiar estado de pedido");
            System.out.println("0. Salir");
            System.out.print("Cual opcion desea: ");

            opcion = sc.nextInt();
            sc.nextLine();

            try{

                switch (opcion) {
    
                    case 1:
                        System.out.print("ID: ");
                        int idProd = sc.nextInt();
                        sc.nextLine();
    
                        System.out.print("Nombre: ");
                        String nombreProd = sc.nextLine();
    
                        System.out.print("Precio: ");
                        double precio = sc.nextDouble();
    
                        System.out.print("Stock: ");
                        int stock = sc.nextInt();
    
                        ejecutar.agregarProducto(idProd, nombreProd, precio, stock);
                        System.out.println("Producto registrado.");
                        break;
    
                    case 2:
                        System.out.print("Id Cliente: ");
                        int idCliente = sc.nextInt();
                        sc.nextLine();
    
                        System.out.print("Nombre: ");
                        String nombreCliente = sc.nextLine();
    
                        System.out.print("Pulse 1 Regular o 2 VIP: ");
                        int tipo = sc.nextInt();
    
                        if (tipo == 1) {
                            ejecutar.agregarCliente(idCliente, nombreCliente);
                        } 
                        else if (tipo == 2) {
                            ejecutar.agregarClienteVIP(idCliente, nombreCliente);
                        } 
                        else {
                            System.out.println("Tipo invalido.");
                        }
    
                        System.out.println("Cliente registrado.");
                        break;
    
                    case 3:
                        System.out.print("Id Pedido: ");
                        int idPedido = sc.nextInt();
    
                        System.out.print("Id Cliente: ");
                        int idClientePedido = sc.nextInt();
    
                        ejecutar.agregarPedido(idPedido, idClientePedido);
                        System.out.println("Pedido creado.");
                        break;
    
                    case 4:
                        System.out.print("Id Pedido: ");
                        int idPed = sc.nextInt();
    
                        System.out.print("Id Producto: ");
                        int idProducto = sc.nextInt();
    
                        System.out.print("Cantidad: ");
                        int cantidad = sc.nextInt();
    
                        ejecutar.agregarProductoPedido(idPed, idProducto, cantidad);
                        System.out.println("Producto agregado al pedido.");
                        break;
    
                    case 5:
                        System.out.print("Id Pedido: ");
                        int verID = sc.nextInt();
                        ejecutar.verDetallePedido(verID);
                        break;
    
                    case 6:
                        ejecutar.ListaProducto();
                        break;
    
                    case 7:
                        ejecutar.ListaPedido();
                        break;
    
                    case 8:
                        System.out.print("Pedido ID: ");
                        int idCambio = sc.nextInt();
    
                        System.out.print("1 para Confirmar y 2 Cancelar: ");
                        int accion = sc.nextInt();
    
                        if (accion == 1) {
                            ejecutar.verificarPedido(idCambio);;
                            System.out.println("Pedido confirmado.");
                        } 
                        else if (accion == 2) {
                            ejecutar.cancelarPedido(idCambio);
                            System.out.println("Pedido cancelado.");
                        } 
                        else {
                            System.out.println("Opcion invalida.");
                        }
                        break;
    
                    case 0:
                        System.out.println("SALIENDO DE LA GESTION DE PRODUCTOS");
                        break;
    
                    default:
                        System.out.println("Opcion invalida");
                        break;
                }
            }catch(ProductoNoEncontradoException e){
                System.out.println("Error: " + e.getMessage());
            }catch(StockInsuficienteException e){
                System.out.println("Error: " + e.getMessage());
            }catch(PedidoIvalidoException e){
                System.out.println("Error: " + e.getMessage());
            }catch(Exception e){
                System.out.println("Error...");
            }finally{
                System.out.println("Proceso exitoso...");
            }

        } while(opcion != 0);

        sc.close();
    }
}

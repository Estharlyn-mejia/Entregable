package Entregable;

import java.util.List;

public class ServicionCliente {
    
    public static void ListarClientes(List<Cliente> lista){
        if(lista.isEmpty()){
            System.out.println("no hay clientes registrados... ");
            return;
        }

        for(Cliente c : lista){
            System.out.println(c);
        }
    }
}

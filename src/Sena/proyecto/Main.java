package Sena.proyecto;

import Sena.proyecto.cliente.Cliente;
import Sena.proyecto.producto.Producto;
import Sena.proyecto.factura.Factura;

import java.util.Scanner;

public class Main {

    static void main(String[] args) {

        System.out.println("=== Minimarket Colombia 🏪 ===");

        Cliente Cliente = new Cliente();
        Cliente cliente = new Cliente(123123, "Samuel", "Ospina Rocha", "samuelosro23@gmail.com","3112646438", "cra99a #135-66");
        cliente.mostrarPerfil();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Quieres actualizar tus datos");
        String valor = scanner.nextLine();

        if(valor.equalsIgnoreCase("SI")){
            System.out.println("Escribe tu nueva direccion: ");

            String nuevaDireccion = scanner.nextLine();

            cliente.actualizarDireccion(nuevaDireccion);

            cliente.mostrarPerfil();
        }
        else{
            System.out.println("vovliendo al inicio");
        }


        System.out.println("=== SISTEMA DE PRODUCTOS - MINIMARKET ===");

        // Creación de un producto usando el constructor completo
        Producto prod1 = new Producto(501, "Arroz Diana 1kg", "Granos", 4500.0, 15);

        // 1. Consultar nombre y categoría usando los Getters
        System.out.println("Producto seleccionado: " + prod1.getNombre());
        System.out.println("Categoría: " + prod1.getCategoria());
        System.out.println("Precio Unitario: $" + prod1.getPrecio());

        // 2. Validar el estado actual del stock
        prod1.mostrarEstadoStock();

        // 3. Simular una compra para calcular el subtotal
        System.out.print("\n¿Cuántas unidades de " + prod1.getNombre() + " deseas llevar?: ");
        int cantidadLlevar = scanner.nextInt();


        double subtotal = prod1.calcularSubtotal(cantidadLlevar);

        if (subtotal > 0) {
            System.out.println("🛒 Subtotal a pagar: $" + subtotal);
        }


        //Simulando una base de datos
        Cliente clienteSamuel = new Cliente(123, "Samuel", "Ospina Rocha", "samuel@gmail.com", "3105551234", "cra99a #135-66");
        Producto leche = new Producto(502, "Leche Entera 1L", "Lácteos", 3800.0, 10);

        System.out.println("=== BIENVENIDO A MINIMARKET COLOMBIA ===");
        System.out.println("Cliente actual: " + clienteSamuel.getName());
        System.out.println("Producto disponible: " + leche.getNombre() + " | Stock: " + leche.getStock());

        // 2. Proceso de compra
        System.out.print("\n¿Cuántas unidades de " + leche.getNombre() + " deseas comprar?: ");
        int cantidadCompra = scanner.nextInt();

        // Validamos primero si hay stock suficiente antes de crear la factura
        if (leche.calcularSubtotal(cantidadCompra) > 0) {

            // 3. Creamos la factura (Le pasamos el cliente y el producto enteros)
            Factura nuevaFactura = new Factura(1001, clienteSamuel, leche, cantidadCompra);

            // 4. Imprimimos el recibo
            nuevaFactura.generarFactura();

            // 5. Verificamos que el stock del producto realmente bajó
            System.out.println("🔍 [Control de Inventario] Nuevo stock de " + leche.getNombre() + ": " + leche.getStock() + " unidades.");

        } else {
            System.out.println("❌ Venta cancelada. Intenta con una cantidad menor.");
        }

        scanner.close();
    }
}





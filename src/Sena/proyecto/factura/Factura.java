package Sena.proyecto.factura;

import Sena.proyecto.cliente.Cliente;
import Sena.proyecto.producto.Producto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Factura {

    private int numeroFactura;
    private String fecha;
    private Cliente cliente;
    private Producto producto;
    private int cantidad;
    private double total;

    // Constructor
    public Factura(int numeroFactura, Cliente cliente, Producto producto, int cantidad) {
        this.numeroFactura = numeroFactura;
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;


        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        this.fecha = dtf.format(LocalDateTime.now());


        this.total = producto.calcularSubtotal(cantidad);

        if (this.total > 0) {
            producto.setStock(producto.getStock() - cantidad);
        }
    }

    public void generarFactura() {
        if (this.total == 0) {
            System.out.println("❌ No se pudo generar la factura debido a un error en el pedido.");
            return;
        }

        System.out.println("\n=========================================");
        System.out.println("       MINIMARKET COLOMBIA 🏪            ");
        System.out.println("          NIT: 900.123.456-1             ");
        System.out.println("=========================================");
        System.out.println("Factura N°: " + numeroFactura);
        System.out.println("Fecha:      " + fecha);
        System.out.println("-----------------------------------------");
        System.out.println("CLIENTE:");
        System.out.println("Nombre:    " + cliente.getName() + " " + cliente.getlastname());
        System.out.println("Teléfono:  " + cliente.getTelefono());
        System.out.println("Dirección: " + cliente.getDireccionEnvio());
        System.out.println("-----------------------------------------");
        System.out.println("DETALLE DE COMPRA:");
        System.out.println("Prod:      " + producto.getNombre() + " (" + producto.getCategoria() + ")");
        System.out.println("Precio U:  $" + producto.getPrecio());
        System.out.println("Cantidad:  " + cantidad);
        System.out.println("-----------------------------------------");
        System.out.println("TOTAL A PAGAR:  $" + total);
        System.out.println("=========================================");
        System.out.println("   ¡Gracias por tu compra!    ");
        System.out.println("=========================================\n");
    }

    // Getters y Setters
    public int getNumeroFactura() { return numeroFactura; }
    public String getFecha() { return fecha; }
    public Cliente getCliente() { return cliente; }
    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double getTotal() { return total; }
}
package Sena.proyecto.producto;

public class Producto {

    public int idProducto;
    public String nombre;
    public String description;
    public int stock;
    public double precio;
    public String categoria;

    public Producto() {
    }

    public Producto(int idProducto, String nombre, String categoria, double precio, int stock) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    public double calcularSubtotal(int cantidad){
        if(cantidad <= 0){
            System.out.println("la cantidad debe ser mayor a cero");
            return 0;
        }

        if (cantidad > this.stock){
            System.out.println("no puedes llevar esa cantidad. Solo quedan " + this.stock + " unidades.");
            return 0;
        }

        return this.precio * cantidad;

    }

    public boolean tieneStock(){
        return this.stock > 0;
    }

    public void mostrarEstadoStock(){
        if(tieneStock()){
            System.out.println("Estado: Disponible (" + this.stock + " en inventario).");
        }
        else {
            System.out.println("Estado: Agotado. No hay existencias");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}

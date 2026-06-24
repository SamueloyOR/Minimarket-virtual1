package Sena.proyecto.cliente;

public class Cliente {

    public int idCliente;
    public String name;
    public String lastname;
    public String correo;
    public String telefono;
    public String direccion;

    public Cliente(){
    }

    public Cliente(int idCliente, String name, String lastname, String correo, String telefono, String direccion) {
        this.idCliente = idCliente;
        this.name = name;
        this.lastname = lastname;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;

    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getlastname(){

        return lastname;
    }

    public void setLastname(String lastname){

        this.lastname = lastname;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccionEnvio() {
        return direccion;
    }

    public void setDireccionEnvio(String direccionEnvio) {
        this.direccion = direccion;
    }

    public void mostrarPerfil(){
        System.out.println("----Perfil----");
        System.out.println("ID: " + idCliente);
        System.out.println("name: " + name);
        System.out.println("Lastname: " + lastname);
        System.out.println("Correo: " + correo);
        System.out.println("Direccion: " + direccion);
    }

    public void actualizarDireccion(String nuevaDireccion){
        if(nuevaDireccion != null && !nuevaDireccion.trim().isEmpty()){
            this.direccion = nuevaDireccion;
            System.out.println("Direccion de envio actualizada");
        }
        else {
            System.out.println("Error: la direccion no puede estar vacia");
        }
    }
}

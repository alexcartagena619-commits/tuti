package modelo;

public class Cliente extends Persona {

    private String telefono;
    private String direccion;

    public Cliente() {
    }

    public Cliente(int id, String nombres, String apellidos, String cedula, String fechaNacimiento, String telefono, String direccion) {
        super(id, nombres, apellidos, cedula, fechaNacimiento);
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}

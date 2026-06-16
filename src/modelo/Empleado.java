package modelo;

public class Empleado extends Persona {

    private String cargo;
    private double sueldo;

    public Empleado() {
    }

    public Empleado(int id, String nombres, String apellidos, String cedula, String fechaNacimiento, String cargo, double sueldo) {
        super(id, nombres, apellidos, cedula, fechaNacimiento);
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
}

package modelo;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Persona {

    private int id;
    private String nombres;
    private String apellidos;
    private String cedula;
    private String fechaNacimiento;

    public Persona() {
    }

    public Persona(int id, String nombres, String apellidos, String cedula, String fechaNacimiento) {
        this.id = id;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.fechaNacimiento = fechaNacimiento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public int calcularEdad() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate nacimiento = LocalDate.parse(fechaNacimiento, fmt);
        LocalDate hoy = LocalDate.now();
        return Period.between(nacimiento, hoy).getYears();
    }

    public boolean validarCedula() {
        if (cedula == null || cedula.length() != 10) {
            return false;
        }
        for (int i = 0; i < 10; i++) {
            if (!Character.isDigit(cedula.charAt(i))) {
                return false;
            }
        }
        int provincia = Integer.parseInt(cedula.substring(0, 2));
        if (provincia < 1 || provincia > 24) {
            return false;
        }
        int tercerDigito = Integer.parseInt(cedula.substring(2, 3));
        if (tercerDigito > 5) {
            return false;
        }
        int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        int suma = 0;
        for (int i = 0; i < 9; i++) {
            int valor = Integer.parseInt(String.valueOf(cedula.charAt(i))) * coeficientes[i];
            if (valor >= 10) {
                valor -= 9;
            }
            suma += valor;
        }
        int digitoVerificador = Integer.parseInt(String.valueOf(cedula.charAt(9)));
        int residuo = suma % 10;
        int resultado = (residuo == 0) ? 0 : 10 - residuo;
        return resultado == digitoVerificador;
    }

    public void separarNombreApellido() {
        System.out.println("Nombres: " + nombres);
        System.out.println("Apellidos: " + apellidos);
    }

    public String grupoEtario() {
        int edad = calcularEdad();
        if (edad >= 0 && edad <= 5) {
            return "Primera Infancia";
        } else if (edad >= 6 && edad <= 17) {
            return "Ninez y Adolescencia";
        } else if (edad >= 18 && edad <= 29) {
            return "Poblacion Joven";
        } else if (edad >= 15 && edad <= 64) {
            return "Poblacion Economicamente Activa";
        } else if (edad >= 65) {
            return "Adulto Mayor";
        }
        return "Sin clasificacion";
    }

    void iprimir() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}

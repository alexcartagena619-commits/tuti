package modelo;

import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Random rand = new Random();

        String[] cargos = {"Mesero", "Cocinero", "Cajero", "Bartender", "Supervisor"};
        String[] categorias = {"Entrada", "Plato Fuerte", "Postre", "Bebida"};
        String[] direcciones = {"Av. Principal 123", "Calle Secundaria 456", "Av. Siempre Viva 789", "Boulevard Central 321"};

        ArrayList<Cliente> clientes = new ArrayList<>();
        ArrayList<Empleado> empleados = new ArrayList<>();
        ArrayList<Producto> listaProductos = new ArrayList<>();
        ArrayList<Pedido> pedidos = new ArrayList<>();
        ArrayList<Sucursal> sucursalesLista = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            String nom = "Cliente " + i;
            String ape = "Apellido " + i;
            int prov = rand.nextInt(24) + 1;
            int tercer = rand.nextInt(6);
            int cuerpo = rand.nextInt(999999);
            String base = String.format("%02d%d%06d", prov, tercer, cuerpo);
            int[] coef = {2, 1, 2, 1, 2, 1, 2, 1, 2};
            int suma = 0;
            for (int j = 0; j < 9; j++) {
                int v = Integer.parseInt(String.valueOf(base.charAt(j))) * coef[j];
                suma += (v >= 10) ? v - 9 : v;
            }
            int digVer = (suma % 10 == 0) ? 0 : 10 - (suma % 10);
            String ced = base + digVer;
            String fecha = String.format("%02d/%02d/%04d", rand.nextInt(28) + 1, rand.nextInt(12) + 1, rand.nextInt(40) + 1970);
            String tel = "09" + String.format("%08d", rand.nextInt(100000000));
            String dir = "Calle " + (rand.nextInt(100) + 1);

            clientes.add(new Cliente(i, nom, ape, ced, fecha, tel, dir));

            String cargo = cargos[rand.nextInt(cargos.length)];
            double sueldo = 400 + rand.nextDouble() * 600;
            empleados.add(new Empleado(i, "Empleado " + i, "Apellido " + i, ced, fecha, cargo, Math.round(sueldo * 100.0) / 100.0));

            String cat = categorias[rand.nextInt(categorias.length)];
            double precio = 2.5 + rand.nextDouble() * 15;
            listaProductos.add(new Producto(i, "Producto " + i, Math.round(precio * 100.0) / 100.0, cat));

            String cli = clientes.get(rand.nextInt(clientes.size())).getNombres();
            String pr = listaProductos.get(rand.nextInt(listaProductos.size())).getNombre();
            int cant = rand.nextInt(5) + 1;
            double prec = listaProductos.get(rand.nextInt(listaProductos.size())).getPrecio();
            pedidos.add(new Pedido(i, cli, pr, cant, Math.round(cant * prec * 100.0) / 100.0));

            String nomSuc = "Sucursal " + i;
            String dirSuc = direcciones[rand.nextInt(direcciones.length)];
            String telSuc = "02" + String.format("%07d", rand.nextInt(10000000));
            sucursalesLista.add(new Sucursal(i, nomSuc, dirSuc, telSuc));
        }

        System.out.println("========== EL TUTI - SISTEMA DE GESTION ==========\n");

        System.out.println("--- CLIENTES (100) ---");
        for (int i = 0; i < clientes.size(); i++) {
            Cliente c = clientes.get(i);
            System.out.println((i + 1) + ". " + c.getNombres() + " " + c.getApellidos()
                    + " | Cedula: " + c.getCedula() + " | Valida: " + c.validarCedula()
                    + " | Edad: " + c.calcularEdad() + " | Grupo: " + c.grupoEtario());
        }

        System.out.println("\n--- EMPLEADOS (100) ---");
        for (int i = 0; i < empleados.size(); i++) {
            Empleado e = empleados.get(i);
            System.out.println((i + 1) + ". " + e.getNombres() + " | Cargo: " + e.getCargo()
                    + " | Sueldo: $" + e.getSueldo() + " | Edad: " + e.calcularEdad());
        }

        System.out.println("\n--- PRODUCTOS (100) ---");
        for (int i = 0; i < listaProductos.size(); i++) {
            Producto p = listaProductos.get(i);
            System.out.println((i + 1) + ". " + p.getNombre() + " | $" + p.getPrecio() + " | " + p.getCategoria());
        }

        System.out.println("\n--- PEDIDOS (100) ---");
        for (int i = 0; i < pedidos.size(); i++) {
            Pedido p = pedidos.get(i);
            System.out.println((i + 1) + ". Cliente: " + p.getCliente() + " | Producto: " + p.getProducto()
                    + " | Cant: " + p.getCantidad() + " | Total: $" + p.getTotal());
        }

        System.out.println("\n--- SUCURSALES (100) ---");
        for (int i = 0; i < sucursalesLista.size(); i++) {
            Sucursal s = sucursalesLista.get(i);
            System.out.println((i + 1) + ". " + s.getNombre() + " | Dir: " + s.getDireccion()
                    + " | Tel: " + s.getTelefono());
        }

        System.out.println("\n=== DEMOSTRACION DE METODOS DE PERSONA ===");
        Cliente demo = clientes.get(0);
        System.out.println("\nCliente seleccionado:");
        demo.separarNombreApellido();
        System.out.println("Cedula: " + demo.getCedula() + " | Valida: " + demo.validarCedula());
        System.out.println("Fecha Nac: " + demo.getFechaNacimiento() + " | Edad: " + demo.calcularEdad() + " años");
        System.out.println("Grupo Etario: " + demo.grupoEtario());

        System.out.println("\nTotal objetos creados: " + (clientes.size() + empleados.size()
                + listaProductos.size() + pedidos.size() + sucursalesLista.size()));

        for (int i = 0; i < 100; i++) {
            Persona p1 = new Persona();
            p1.setNombres("persona" + i);
            p1.iprimir();
        }
    }
}

package org.example;

import org.example.modelo.Direccion;
import org.example.modelo.Empleado;
import org.example.modelo.Telefono;
import org.example.parser.ParserJSON;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final ParserJSON parser = new ParserJSON();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    agregarEmpleado();
                    break;
                case 2:
                    eliminarEmpleado();
                    break;
                case 3:
                    mostrarEmpleados();
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida, intenta de nuevo.");
                break;
            }

            if (opcion != 4) {
                System.out.println("\nPresione ENTER para continuar...");
                scanner.nextLine();
            }

        } while (opcion != 4);
        parser.guardarCambios();
        scanner.close();
    }

    // --- MÉTODOS DEL MENÚ ---

    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Agregar empleado");
        System.out.println("2. Eliminar empleado");
        System.out.println("3. Mostrar lista de empleados");
        System.out.println("4. Salir");
        System.out.print("Selecciona una opción: ");
    }

    private static void agregarEmpleado() {
        Empleado empleado = new Empleado();

        System.out.print("Nombre: ");
        empleado.setNombre(scanner.nextLine());

        System.out.print("Apellido: ");
        empleado.setApellido(scanner.nextLine());

        System.out.print("Edad: ");
        empleado.setEdad(leerEntero());

        empleado.setDir(leerDireccion());
        empleado.setTelefonos(leerTelefonos());

        parser.agregarEmp(empleado);
        System.out.println("Empleado agregado correctamente.");
        parser.guardarCambios();
    }

    private static void eliminarEmpleado() {
        parser.contenido();
        System.out.print("Selecciona el número del empleado a eliminar: ");
        int num = leerEntero();

        int total = parser.obtenerEmpleados().size();
        if (total <= 1) {
            System.out.println("No se puede eliminar, ya existe el mínimo de empleados.");
            return;
        }

        if (num > 0 && num <= total) {
            parser.borrarEmpleado(num);
            System.out.println("Empleado eliminado correctamente.");
            parser.guardarCambios();
        } else {
            System.out.println("Número inválido, intenta de nuevo.");
        }
    }

    private static void mostrarEmpleados() {
        System.out.println("\n--- LISTA DE EMPLEADOS ---");
        parser.contenido();
    }

    private static Direccion leerDireccion() {
        Direccion dir = new Direccion();

        System.out.print("Calle: ");
        dir.setCalle(scanner.nextLine());

        System.out.print("Ciudad/Delegación: ");
        dir.setCiudad(scanner.nextLine());

        System.out.print("Estado: ");
        dir.setEstado(scanner.nextLine());

        System.out.print("Código postal: ");
        dir.setCp(leerEntero());

        return dir;
    }

    private static List<Telefono> leerTelefonos() {
        List<Telefono> lista = new ArrayList<>();

        System.out.print("¿Cuántos teléfonos deseas agregar? ");
        int cantidad = leerEntero();

        for (int i = 0; i < cantidad; i++) {
            System.out.println("Teléfono " + (i + 1) + ":");
            Telefono tel = new Telefono();

            System.out.print("Tipo: ");
            tel.setTipo(scanner.nextLine());

            System.out.print("Número: ");
            tel.setNumero(scanner.nextLine());

            lista.add(tel);
        }

        return lista;
    }

    private static int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Debes ingresar un número: ");
            }
        }
    }
}

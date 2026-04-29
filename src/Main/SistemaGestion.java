package Main;
import java.util.ArrayList;
import java.util.Scanner;

public class SistemaGestion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> usuarios = new ArrayList<>();

        int opcion;

        do {

            mostrarMenu();

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    verUsuarios(usuarios);
                    break;

                case 2:
                    agregarUsuario(usuarios, sc);
                    break;

                case 3:
                    buscarUsuario(usuarios, sc);
                    break;

                case 4:
                    eliminarUsuario(usuarios, sc);
                    break;

                case 5:
                    System.out.println("¡Nos vemos :D!");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

            System.out.println();

        } while (opcion != 5);

        sc.close();
    }

    //Aca muestra el menu
    public static void mostrarMenu() {

        System.out.println("=== SISTEMA DE GESTIÓN ===");
        System.out.println("1. Ver usuarios");
        System.out.println("2. Agregar usuario");
        System.out.println("3. Buscar usuario");
        System.out.println("4. Eliminar usuario");
        System.out.println("5. Salir");
    }

    //Aqui es para ver el usuario
    public static void verUsuarios(ArrayList<String> usuarios) {

        if (usuarios.isEmpty()) {

            System.out.println("No hay usuarios registrados.");

        } else {

            System.out.println("--- Lista de usuarios ---");

            for (int i = 0; i < usuarios.size(); i++) {

                System.out.println((i + 1) + ". " + usuarios.get(i));
            }
        }
    }

    //Aca se agrega el usuario
    public static void agregarUsuario(ArrayList<String> usuarios, Scanner sc) {

        System.out.print("Ingrese el nombre del usuario: ");
        String nombre = sc.nextLine();

        usuarios.add(nombre);

        System.out.println("Usuario \"" + nombre + "\" agregado correctamente.");
    }

    //Aca se busca el usuario
    public static void buscarUsuario(ArrayList<String> usuarios, Scanner sc) {

        System.out.print("Ingrese el nombre a buscar: ");
        String nombre = sc.nextLine();

        if (usuarios.contains(nombre)) {

            System.out.println("El usuario \"" + nombre + "\" sí existe.");

        } else {

            System.out.println("El usuario \"" + nombre + "\" no existe.");
        }
    }

    //Aca se elimina el usuario
    public static void eliminarUsuario(ArrayList<String> usuarios, Scanner sc) {

        System.out.print("Ingrese el nombre a eliminar: ");
        String nombre = sc.nextLine();

        if (usuarios.remove(nombre)) {

            System.out.println("Usuario \"" + nombre + "\" eliminado correctamente.");

        } else {

            System.out.println("El usuario \"" + nombre + "\" no existe.");
        }
    }
}
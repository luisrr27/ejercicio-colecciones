import java.util.ArrayList;
import java.util.Scanner;

public class ListaEstudiantes {

    public static void main(String[] args) {
        ArrayList<String> estudiantes = new ArrayList<>();
        try (Scanner sc = new Scanner(System.in)) {
            int opcion;
            
            do {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Agregar estudiante");
                System.out.println("2. Mostrar estudiantes");
                System.out.println("3. Buscar estudiante");
                System.out.println("4. Eliminar estudiante");
                System.out.println("5. Salir");
                System.out.print("Elige una opción: ");
                opcion = sc.nextInt();
                sc.nextLine(); // limpiar buffer
                
                switch (opcion) {
                    case 1 -> {
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        estudiantes.add(nombre);
                        System.out.println("Estudiante agregado.");
                    }
                        
                    case 2 -> {
                        System.out.println("Lista de estudiantes:");
                        for (String e : estudiantes) {
                            System.out.println("- " + e);
                        }
                    }
                        
                    case 3 -> {
                        System.out.print("Nombre a buscar: ");
                        String buscar = sc.nextLine();
                        if (estudiantes.contains(buscar)) {
                            System.out.println("Sí está en la lista.");
                        } else {
                            System.out.println("No encontrado.");
                        }
                    }
                        
                    case 4 -> {
                        System.out.print("Nombre a eliminar: ");
                        String eliminar = sc.nextLine();
                        if (estudiantes.remove(eliminar)) {
                            System.out.println("Eliminado.");
                        } else {
                            System.out.println("No existe.");
                        }
                    }
                        
                    case 5 -> System.out.println("Saliendo...");
                        
                    default -> System.out.println("Opción inválida.");
                }
                
            } while (opcion != 5);
        }
    }
}
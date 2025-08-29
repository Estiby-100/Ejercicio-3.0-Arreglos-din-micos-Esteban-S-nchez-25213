/*
 * Clase: Main
 * Autor: Esteban Sánchez
 * Carné: 25213
 * Descripción: representa la vista y el controlador del sistema de gestión de un gimnasio.
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 * Fecha de creación: 29/08/2025
 * Última modificación: 29/08/2025
 */
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Gimnasio gimnasio = new Gimnasio();
//aqui se crea el menu del gimnasio
        int opcion = 0;
        while (opcion != 7) {
            System.out.println("MENÚ GIMNASIO");
            System.out.println("1. Registrar miembro");
            System.out.println("2. Registrar entrenador");
            System.out.println("3. Registrar rutina");
            System.out.println("4. Asignar rutina a miembro");
            System.out.println("5. Asignar entrenador a miembro");
            System.out.println("6. Reportes");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            if (opcion == 1) { //al elegir la opcion 1, se registra un miembro, lo mismo sucede con las demas opciones
                System.out.print("ID del miembro: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Nombre del miembro: ");
                String nombre = sc.nextLine();
                Miembro m = new Miembro(id, nombre);
                gimnasio.registrarMiembro(m);
                System.out.println("Miembro registrado.");
            }

            else if (opcion == 2) {
                System.out.print("Nombre del entrenador: ");
                String nombre = sc.nextLine();
                System.out.print("Especialidad: ");
                String esp = sc.nextLine();
                Entrenador e = new Entrenador(nombre, esp);
                gimnasio.registrarEntrenador(e);
                System.out.println("Entrenador registrado.");
            }

            else if (opcion == 3) {
                System.out.print("Nombre de la rutina: ");
                String nombre = sc.nextLine();
                Rutina r = new Rutina(nombre);
                gimnasio.registrarRutina(r);
                System.out.println("Rutina registrada.");
            }

            else if (opcion == 4) {
                System.out.print("ID del miembro: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Nombre de la rutina: ");
                String nomRutina = sc.nextLine();

                boolean ok = gimnasio.asignarRutinaMiembro(id, nomRutina);
                if (ok) {
                    System.out.println("Rutina asignada correctamente.");
                } else {
                    System.out.println("Error: miembro o rutina no encontrado.");
                }
            }

            else if (opcion == 5) {
                System.out.print("ID del miembro: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Nombre del entrenador: ");
                String nomEntrenador = sc.nextLine();

                boolean ok = gimnasio.asignarEntrenadorMiembro(id, nomEntrenador);
                if (ok) {
                    System.out.println("Entrenador asignado correctamente.");
                } else {
                    System.out.println("Error: miembro o entrenador no encontrado.");
                }
            }

            else if (opcion == 6) {
                System.out.println("\n--- Reportes ---");
                Rutina r = gimnasio.obtenerRutinaMasPopular();
                if (r != null) {
                    System.out.println("Rutina más popular: " + r.getNombre());
                } else {
                    System.out.println("No hay datos suficientes.");
                }

                int activas = gimnasio.obtenerRutinasActivas();
                System.out.println("Rutinas activas: " + activas);

                Entrenador e = gimnasio.obtenerEntrenadorConMasAlumnos();
                if (e != null) {
                    System.out.println("Entrenador con más alumnos: " + e.getNombre());
                } else {
                    System.out.println("No hay entrenadores registrados.");
                }
            }

            else if (opcion == 7) {
                System.out.println("Saliendo del sistema...");
            }

            else {
                System.out.println("Opción inválida.");
            }
        }

        sc.close();
    }
}

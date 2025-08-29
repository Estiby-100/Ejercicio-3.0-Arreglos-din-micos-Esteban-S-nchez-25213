/*
 * Clase: Entrenador
 * Autor: Esteban Sánchez
 * Carné: 25213
 * Descripción: representa un entrenador en el gimnasio y sus atributos.
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 * Fecha de creación: 29/08/2025
 * Última modificación: 29/08/2025
 */
import java.util.ArrayList;
 public class Entrenador {

    
    private String nombre;                   // Nombre del entrenador
    private String especialidad;             // Ej: pesas, zumba, funcional, etc.
    private ArrayList<Miembro> listaAlumnos; // Alumnos asignados

    //aqui se crea el entrenador
    public Entrenador(String nombre, String especialidad) {
        if (nombre != null) {
            this.nombre = nombre;
        } else {
            this.nombre = "";
        }
//aqui se asigna la especialidad del entrenador
        if (especialidad != null) {
            this.especialidad = especialidad;
        } else {
            this.especialidad = "";
        }
//por defecto se crea una lista vacia de alumnos
        this.listaAlumnos = new ArrayList<>();
    }

   
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null) {
            this.nombre = nombre;
        } else {
            this.nombre = "";
        }
    }

    public String getEspecialidad() {
        return especialidad;
    }
//aqui se asigna la especialidad del entrenador
    public void setEspecialidad(String especialidad) {
        if (especialidad != null) {
            this.especialidad = especialidad;
        } else {
            this.especialidad = "";
        }
    }

    public ArrayList<Miembro> getListaAlumnos() {
        return listaAlumnos;
    }

   //aqui se agrega un alumno a la lista de alumnos del entrenador
    public void agregarAlumno(Miembro m) {
        if (m != null && !listaAlumnos.contains(m)) {
            listaAlumnos.add(m);
        }
    }

    public int obtenerCantidadAlumnos() {
        return listaAlumnos.size();
    }
//aqui se muestra la informacion del entrenador
    public String mostrarInfo() {
        return "Entrenador: " + nombre + "\n" +
               "Especialidad: " + especialidad + "\n" +
               "Cantidad de alumnos: " + obtenerCantidadAlumnos();
    }
}
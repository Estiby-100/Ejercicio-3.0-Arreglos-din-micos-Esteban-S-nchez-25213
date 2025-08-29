/*
 * Clase: Rutina
 * Autor: Esteban Sánchez
 * Carné: 25213
 * Descripción: representa una rutina de ejercicios en el gimnasio. Una rutina tiene un nombre (por ejemplo: Push Pull Legs, Full Body, Zumba, etc.),
 * puede estar activa o inactiva, y contiene una lista de ejercicios.
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 * Fecha de creación: 29/08/2025
 * Última modificación: 29/08/2025
 */

import java.util.ArrayList;
public class Rutina {

   
    private String nombre;                 // Nombre de la rutina
    private boolean activa;                // true = activa, false = inactiva
    private ArrayList<String> ejercicios;  // Lista de ejercicios

    
   //aqui se crea la rutina
    public Rutina(String nombre) {
        if (nombre != null) {
            this.nombre = nombre;
        } else {
            this.nombre = "";
        }

        this.activa = true; // Por defecto todas las rutinas se crean activas
        this.ejercicios = new ArrayList<>();
    }

 
    public String getNombre() {
        return nombre;
    }
//aqui se asigna el nombre de la rutina
    public void setNombre(String nombre) {
        if (nombre != null) {
            this.nombre = nombre;
        } else {
            this.nombre = "";
        }
    }
//aqui se obtiene si la rutina esta activa o inactiva
    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public ArrayList<String> getEjercicios() {
        return ejercicios;
    }

   
//aqui se muestra la informacion de la rutina
    public String mostrarInfo() {
        String estado = activa ? "Activa" : "Inactiva";

        return "Rutina: " + nombre + "\n" +
               "Estado: " + estado + "\n" +
               "Cantidad de ejercicios: " + ejercicios.size();
    }
}
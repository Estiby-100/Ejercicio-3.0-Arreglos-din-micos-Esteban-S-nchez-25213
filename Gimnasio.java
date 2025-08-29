/*
 * Clase: Rutina
 * Autor: Esteban Sánchez
 * Carné: 25213
 * Descripción: representa el gimnasio y gestiona las listas de miembros, entrenadores y rutinas.
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 * Fecha de creación: 29/08/2025
 * Última modificación: 29/08/2025
 */
import java.util.ArrayList;
public class Gimnasio {

    
    private ArrayList<Miembro> listaMiembros;
    private ArrayList<Entrenador> listaEntrenadores;
    private ArrayList<Rutina> listaRutinas;

   //aqui se hacen listas vacias de miembros, entrenadores y rutinas
    public Gimnasio() {
        this.listaMiembros = new ArrayList<Miembro>();
        this.listaEntrenadores = new ArrayList<Entrenador>();
        this.listaRutinas = new ArrayList<Rutina>();
    }

  //aqui se obtienen las listas de miembros, entrenadores y rutinas
    public ArrayList<Miembro> getListaMiembros() {
        return listaMiembros;
    }

    public ArrayList<Entrenador> getListaEntrenadores() {
        return listaEntrenadores;
    }

    public ArrayList<Rutina> getListaRutinas() {
        return listaRutinas;
    }

    //aqui se registran los miembros, entrenadores y rutinas
    public void registrarMiembro(Miembro m) {
        if (m != null && !listaMiembros.contains(m)) { // evitar duplicados
            listaMiembros.add(m); // agregar miembro a la lista
        }
    }

    public void registrarEntrenador(Entrenador e) {
        if (e != null && !listaEntrenadores.contains(e)) { //realiza lo mismo que el metodo de arriba
            listaEntrenadores.add(e);
        }
    }

    public void registrarRutina(Rutina r) {
        if (r != null && !listaRutinas.contains(r)) { //realiza lo mismo que el metodo de arriba
            listaRutinas.add(r);
        }
    }


//aqui se asigna una rutina a un miembro
    public boolean asignarRutinaMiembro(int idMiembro, String nombreRutina) {
        Miembro m = buscarMiembroPorId(idMiembro);
        if (m == null) { //si no se encuentra el miembro, retorna falso
            return false;
        }

        Rutina r = buscarRutinaPorNombre(nombreRutina);
        if (r == null) { //si no se encuentra la rutina, retorna falso
            return false;
        }

        m.asignarRutina(r);
        return true;
    }

    public boolean asignarEntrenadorMiembro(int idMiembro, String nombreEntrenador) {
        Miembro m = buscarMiembroPorId(idMiembro);
        if (m == null) {
            return false;
        }

        Entrenador e = buscarEntrenadorPorNombre(nombreEntrenador);
        if (e == null) {
            return false;
        }

        // Si el miembro ya tenía entrenador, lo quitamos de la lista del anterior
        Entrenador anterior = m.getEntrenadorAsignado();
        if (anterior != null) {
            ArrayList<Miembro> alumnosAnterior = anterior.getListaAlumnos();
            // quitar la referencia de m si existe
            int i = 0;
            while (i < alumnosAnterior.size()) {
                Miembro actual = alumnosAnterior.get(i);
                if (actual != null && actual.equals(m)) {
                    alumnosAnterior.remove(i);
                    
                } else {
                    i = i + 1;
                }
            }
        }

        // Asignar nuevo entrenador y actualizar su lista de alumnos
        m.asignarEntrenador(e);
        e.agregarAlumno(m);
        return true;
    }

    //aqui se obtiene la rutina mas popular, la cantidad de rutinas activas y el entrenador con mas alumnos
    public Rutina obtenerRutinaMasPopular() {
        if (listaRutinas.isEmpty() || listaMiembros.isEmpty()) { // si no hay rutinas o miembros, no se puede determinar la más popular
            return null;
        }

        Rutina masPopular = null;
        int maxConteo = -1;

        // Para cada rutina, contamos cuántos miembros la tienen asignada
        int i = 0;
        while (i < listaRutinas.size()) {
            Rutina r = listaRutinas.get(i);
            if (r != null) {
                int conteo = 0;

                int j = 0;
                while (j < listaMiembros.size()) {
                    Miembro m = listaMiembros.get(j);
                    if (m != null && m.getRutinaAsignada() == r) {
                        conteo = conteo + 1;
                    }
                    j = j + 1;
                }

                if (conteo > maxConteo) {
                    maxConteo = conteo;
                    masPopular = r;
                }
            }
            i = i + 1;
        }

        return masPopular;
    }
//aqui se obtiene la cantidad de rutinas activas
    public int obtenerRutinasActivas() {
        int conteo = 0;
        int i = 0;
        while (i < listaRutinas.size()) {
            Rutina r = listaRutinas.get(i);
            if (r != null && r.isActiva()) {
                conteo = conteo + 1;
            }
            i = i + 1;
        }
        return conteo;
    }

    public Entrenador obtenerEntrenadorConMasAlumnos() {
        if (listaEntrenadores.isEmpty()) {
            return null;
        }

        Entrenador top = null;
        int max = -1;

        int i = 0;
        while (i < listaEntrenadores.size()) {
            Entrenador e = listaEntrenadores.get(i);
            if (e != null) {
                int cantidad = e.obtenerCantidadAlumnos();
                if (cantidad > max) {
                    max = cantidad;
                    top = e;
                }
            }
            i = i + 1;
        }

        return top;
    }

//aqui se buscan los miembros, entrenadores y rutinas por su id o nombre
    private Miembro buscarMiembroPorId(int id) {
        int i = 0;
        while (i < listaMiembros.size()) {
            Miembro m = listaMiembros.get(i);
            if (m != null && m.getIdMiembro() == id) {
                return m;
            }
            i = i + 1;
        }
        return null;
    }

    private Entrenador buscarEntrenadorPorNombre(String nombre) {
        if (nombre == null) {
            return null;
        }
        int i = 0;
        while (i < listaEntrenadores.size()) {
            Entrenador e = listaEntrenadores.get(i);
            if (e != null) {
                String n = e.getNombre();
                if (n != null && n.equals(nombre)) {
                    return e;
                }
            }
            i = i + 1;
        }
        return null;
    }

    private Rutina buscarRutinaPorNombre(String nombre) {
        if (nombre == null) {
            return null;
        }
        int i = 0;
        while (i < listaRutinas.size()) {
            Rutina r = listaRutinas.get(i);
            if (r != null) {
                String n = r.getNombre();
                if (n != null && n.equals(nombre)) {
                    return r;
                }
            }
            i = i + 1;
        }
        return null;
    }
}

/*
 * Clase: Miembro
 * Autor: Esteban Sánchez
 * Carné: 25213
 * Descripción: representa un miembro del gimnasio con sus atributos y métodos.
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 * Fecha de creación: 29/08/2025
 * Última modificación: 29/08/2025
 */

public class Miembro {

    private int idMiembro;                 // Identificador único del miembro
    private String nombre;                 // Nombre del socio
    private String tipoMembresia;          // Siempre será "Mensual"
    private Rutina rutinaAsignada;         // puede ser null
    private Entrenador entrenadorAsignado; // puede ser null

  
    // aqui se crea el miembro
    public Miembro(int idMiembro, String nombre) {
        this.idMiembro = idMiembro;

        if (nombre != null) {
            this.nombre = nombre;
        } else {
            this.nombre = "";
        }

        // Por defecto todos los miembros son "Mensual"
        this.tipoMembresia = "Mensual";
    }

    //aqui se obtienen y asignan los atributos del miembro
    public int getIdMiembro() {
        return idMiembro;
    }

    public void setIdMiembro(int idMiembro) {
        this.idMiembro = idMiembro;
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

    public String getTipoMembresia() {
        return tipoMembresia;
    }

    public Rutina getRutinaAsignada() {
        return rutinaAsignada;
    }

    public Entrenador getEntrenadorAsignado() {
        return entrenadorAsignado;
    }

    
    public void asignarRutina(Rutina r) {
        this.rutinaAsignada = r;
    }

    public void asignarEntrenador(Entrenador e) {
        this.entrenadorAsignado = e;
    }

    public String mostrarInfo() { //aqui se muestra la informacion del miembro
        String nombreRutina;
        if (rutinaAsignada != null) {
            nombreRutina = rutinaAsignada.getNombre();
        } else {
            nombreRutina = "Sin rutina";
        }
//aqui se muestra la informacion del entrenador asignado al miembro
        String nombreEntrenador;
        if (entrenadorAsignado != null) {
            nombreEntrenador = entrenadorAsignado.getNombre();
        } else {
            nombreEntrenador = "Sin entrenador";
        }

        return "Miembro #" + idMiembro + "\n" +
               "Nombre: " + nombre + "\n" +
               "Membresía: " + tipoMembresia + "\n" +
               "Rutina: " + nombreRutina + "\n" +
               "Entrenador: " + nombreEntrenador;
    }

//esto sirve para comparar miembros por su id
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Miembro otro = (Miembro) obj;
        return this.idMiembro == otro.idMiembro;
    }
}
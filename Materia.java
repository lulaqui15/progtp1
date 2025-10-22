public class Materia {
    private String nombre;
    private String codigo;
    private double calificacion;
    private Profesor profesor;

    public Materia(String nombre, String codigo, Profesor profesor, double calificacion) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.profesor = profesor;
        this.calificacion = calificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public String toString() {
        return "Materia: " + nombre + 
               " - Código: " + codigo + 
               " - Profesor: " + profesor.getNombre() + 
               " - Calificación: " + calificacion;
    }
}

public class Estudiante  extends Persona implements MiembroUniversidad {
    private String carrera;
    private double promedio; 
    private Materia[] materias;
    private int cantidadMaterias;

    public Estudiante (String nombre, String apellido,int edad ,String documento,String carrera) {
   super (nombre, apellido, edad, documento);
   this.carrera= carrera;
   this.promedio= 0.0;  
   this.materias= new Materia[10];
   this.cantidadMaterias= 0;
    } 
    public void agregarMateria (Materia materia) {
        if (cantidadMaterias < materias.length) {
            materias[cantidadMaterias] = materia;
            cantidadMaterias++;
        } else {
            System.out.println("No se pueden agregar más materias.");
        }
    }
      public double calcularPromedio() {
        if (cantidadMaterias == 0) return 0;
        double suma = 0;
        for (int i = 0; i < cantidadMaterias; i++) {
            suma += materias[i].getCalificacion();
        }
        promedio = suma / cantidadMaterias;
        return promedio;
    }
  public String obtenerRol (){
    return "Estudiante";
  }
public String obtenerInformacion (){
    return "Estudiante: " + nombre + " " + apellido + " - Carrera: " + carrera + " - Promedio: " + promedio;

}
public String getCarrera (){
    return carrera;
}





}


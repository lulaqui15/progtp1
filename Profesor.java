public class Profesor extends Persona implements MiembroUniversidad {
  private String especialidad;
  private Materia [] materiasAsignadas ; 
  private int cantidadMaterias; 
  public Profesor (String nombre,String apellido , int edad, String documento , String especialidad){   
      super(nombre, apellido, edad, documento);
      this.especialidad = especialidad;
      this.materiasAsignadas = new Materia[5];
      this.cantidadMaterias = 0;
  }
public void asignarMateria(Materia materia){
    if (cantidadMaterias < materiasAsignadas.length) {
        materiasAsignadas[cantidadMaterias] = materia;
        cantidadMaterias++;
    } else {
        System.out.println("No se pueden asignar más materias.");
    }
}

public String obtenerRol (){
    return "Profesor";
}

public String obtenerInformacion (){
    return "Profesor: " + nombre + " " + apellido + " - Especialidad: " + especialidad + " - Materias Asignadas: " + cantidadMaterias;

}
}

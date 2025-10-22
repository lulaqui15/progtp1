public class Main {
    public static void main(String[] args) {
        // Se crea una universidad con nombre y dirección
        Universidad uni = new Universidad("UNViMe", "San Luis");

        // Se crea un profesor con sus datos
        Profesor prof1 = new Profesor("Marta", "Gómez", 45, "12345678", "Matemática");

        // Se crea una materia con nombre, código, créditos y calificación
        Materia mat1 = new Materia("Cálculo I", "MAT101", prof1, 8.5);


        // Se asigna la profesora a la materia
        mat1.setProfesor(prof1);

        Estudiante est2 = new Estudiante("Claudia", "Lucero", 31, "333334", "Psicologia");
        est2.agregarMateria(mat1);

        // Se crea un estudiante y se le agrega la materia
        Estudiante est1 = new Estudiante("Adriana", "Pérez", 21, "45871234", "Sistemas");
        est1.agregarMateria(mat1);
        est1.calcularPromedio(); // Calcula el promedio del estudiante

        // Se agregan los miembros a la universidad
        uni.agregarMiembro(prof1);
          
        uni.agregarMiembro(est1);

        uni.agregarMiembro(est2);
        

        // Se muestran todos los miembros de la universidad
        System.out.println("===  LISTA DE MIEMBROS DE LA UNIVERSIDAD  ===");
        uni.listarMiembros();
    }
}

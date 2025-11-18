public class Main {
    public static void main(String[] args) {
        
        Universidad uni = new Universidad("UNViMe", "San Luis");


        Profesor prof1 = new Profesor("Marta", "Gómez", 45, "12345678", "Matemática");

        
        Materia mat1 = new Materia("Cálculo I", "MAT101", prof1, 8.5);


        
        mat1.setProfesor(prof1);

        Estudiante est2 = new Estudiante("Claudia", "Lucero", 31, "333334", "Psicologia");
        est2.agregarMateria(mat1);

        
        Estudiante est1 = new Estudiante("Adriana", "Pérez", 21, "45871234", "Sistemas");
        est1.agregarMateria(mat1);
        est1.calcularPromedio(); 

        
        uni.agregarMiembro(prof1);

        uni.agregarMiembro(est1);

        uni.agregarMiembro(est2);
        

        
        System.out.println("===  LISTA DE MIEMBROS DE LA UNIVERSIDAD  ===");
        uni.listarMiembros();
    }
}

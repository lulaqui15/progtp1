public class Universidad {

    
    private String nombre;             
    private String direccion;          
    private MiembroUniversidad[] miembros; // Arreglo que guarda profesores y estudiantes
    private int cantidadMiembros;       

    // Constructor: inicializa la universidad con nombre y dirección
    public Universidad(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.miembros = new MiembroUniversidad[100]; 
        this.cantidadMiembros = 0;                   
    }

    // Método para agregar profesores o estudiantes al arreglo
    public void agregarMiembro(MiembroUniversidad miembro) {
        if (cantidadMiembros < miembros.length) {
            miembros[cantidadMiembros] = miembro; // guarda el miembro en el arreglo
            cantidadMiembros++;                   // aumenta el contador
        } else {
            System.out.println("No se pueden agregar más miembros.");
        }
    }

    // Muestra todos los miembros de la universidad
    public void listarMiembros() {
        for (int i = 0; i < cantidadMiembros; i++) {
            // Uso los métodos de la interfaz MiembroUniversidad
            System.out.println(
                "Miembro " + (i + 1) + ": " +
                miembros[i].obtenerRol() +          // muestra si es Estudiante o Profesor
                " - Información: " + miembros[i].obtenerInformacion()
            );
        }
    }
    public void mostrarInfoUniversidad() {
    System.out.println("Universidad: " + nombre + " - Dirección: " + direccion);
}

}

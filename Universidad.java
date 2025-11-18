public class Universidad {

    
    private String nombre;             
    private String direccion;          
    private MiembroUniversidad[] miembros; 
    private int cantidadMiembros;       


    public Universidad(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.miembros = new MiembroUniversidad[100]; 
        this.cantidadMiembros = 0;                   
    }


    public void agregarMiembro(MiembroUniversidad miembro) {
        if (cantidadMiembros < miembros.length) {
            miembros[cantidadMiembros] = miembro; 
            cantidadMiembros++;                   
        } else {
            System.out.println("No se pueden agregar más miembros.");
        }
    }


    public void listarMiembros() {
        for (int i = 0; i < cantidadMiembros; i++) {

            System.out.println(
                "Miembro " + (i + 1) + ": " +
                miembros[i].obtenerRol() +         
                " - Información: " + miembros[i].obtenerInformacion()
            );
        }
    }
    public void mostrarInfoUniversidad() {
    System.out.println("Universidad: " + nombre + " - Dirección: " + direccion);
}

}

public class Estudiantes {
    private String nombre;
    private int edad;
    private String email;
    private String tipoIdentificacion;
    private int numeroIdentificacion;

      public Estudiantes(String nombre, int edad, String email,  String tipoIdentificacion, int numeroIdentificacion) {
        this.nombre = nombre;
        this.edad = edad;
        this.email = email;
        this.tipoIdentificacion = tipoIdentificacion;
        this.numeroIdentificacion = numeroIdentificacion;
    }
        public String toString() {
        return "Nombre: " + nombre +
               ", Edad: " + edad +
               ", Email: " + email +
               ", Tipo ID: " + tipoIdentificacion +
               ", Número ID: " + numeroIdentificacion;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return this.edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTipoIdentificacion() {
        return this.tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public int getNumeroIdentificacion() {
        return this.numeroIdentificacion;
    }

    public void setNumeroIdentificacion(int numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

}

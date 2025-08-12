public class Docente {
private String nombreDocente;
private String tipoIdentificacion;
private int numeroIdentificacion;
private String correo;
private String celular;

public Docente (String nombreDocente, String tipoIdentificacion, int numeroIdentificacion,  String correo, String celular) {
        this.nombreDocente = nombreDocente;
        this.tipoIdentificacion = tipoIdentificacion;
        this.numeroIdentificacion = numeroIdentificacion;
        this.correo = correo;
        this.celular = celular;
    }

     public String toString() {
        return "Nombre Docente: " + nombreDocente +
               ", Tipo ID: " + tipoIdentificacion +
               ", Número ID: " + numeroIdentificacion +
               ", Correo: " + correo+
               ", Celular: "+ celular;


    }
    public String getNombreDocente() {
        return this.nombreDocente;
    }

    public void setNombreDocente(String nombreDocente) {
        this.nombreDocente = nombreDocente;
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

    public void setNumeroIdentificacion(int numeroidentificacion) {
        this.numeroIdentificacion = numeroidentificacion;
    }

    public String getCorreo() {
        return this.correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCelular() {
        return this.celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

}

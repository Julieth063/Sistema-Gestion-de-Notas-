public class notas {
private double notas;
private String tipoActividad;

 public notas(double nota, String tipoActividad) {
        this.notas = nota;
        this.tipoActividad = tipoActividad;

    }
   public String toString() {
        return "Tipo de Actividad: " + tipoActividad + ", Nota: " + notas;
    }

    public double getNotas() {
        return this.notas;
    }

    public void setNotas(double notas) {
        this.notas = notas;
    }

    public String getTipoActividad() {
        return this.tipoActividad;
    }

    public void setTipoActividad(String tipoActividad) {
        this.tipoActividad = tipoActividad;
    }






}



public class App {
    public static void main(String[] args) throws Exception {
          Estudiantes[] listaEstudiantes = new Estudiantes[2];
          notas[] notasEstudiante =new notas [2];
          Docente[] listaDocentes =new Docente[2];

       
        listaEstudiantes[0] = new Estudiantes("Laura Torres", 21, "laura@example.com", "CC", 1001234567);
        listaEstudiantes[1] = new Estudiantes("Carlos Ruiz", 23, "carlos@example.com", "TI", 1007654321);

        notasEstudiante[0] = new notas(4.0, "Parcial 1");
        notasEstudiante[1] = new notas(3.5, "Parcial 1");
        
        listaDocentes[0] = new Docente( "Juan Perez", "CC", 10356323, "juan@gmail.com", "3124578222");
        listaDocentes[1] = new Docente( "Pedro Perez", "CC", 10352223, "pedro@gmail.com", "3124521222");
    

        for (int i = 0; i < listaEstudiantes.length; i++) {
            System.out.println(listaEstudiantes[i]);
            System.out.println(notasEstudiante[i]);
            System.out.println(listaDocentes[i]);
            System.out.println("----------------------------");
        }
        
    }
}

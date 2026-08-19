 public class Main {

    public static void main(String[] args) {

        Estudiante estudiante1 = new Estudiante();
        estudiante1.nombre = "Juan";
        estudiante1.edad = 18;
        estudiante1.nota = 4.5;

        Estudiante estudiante2 = new Estudiante();
        estudiante2.nombre = "Mateo";
        estudiante2.edad = 19;
        estudiante2.nota = 4.0;

        Estudiante estudiante3 = new Estudiante();
        estudiante3.nombre = "Carlos";
        estudiante3.edad = 18;
        estudiante3.nota = 3.8;

        estudiante1.mostrarInformacion();
        estudiante2.mostrarInformacion();
        estudiante3.mostrarInformacion();

        estudiante1.estudiar();
        estudiante2.estudiar();
        estudiante3.estudiar();
    }
}
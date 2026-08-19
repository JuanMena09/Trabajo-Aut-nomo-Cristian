public class Estudiante {

    String nombre;
    int edad;
    double nota;

    void estudiar() {
        System.out.println(nombre + " está estudiando");
    }

    void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Nota: " + nota);
    }
}


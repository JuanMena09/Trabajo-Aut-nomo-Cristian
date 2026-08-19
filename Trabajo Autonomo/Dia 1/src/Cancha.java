public class Cancha {

    double ladoA;
    double ladoB;

    double calcularArea() {
        return ladoA * ladoB;
    }

    void mostrarInformacion() {
        System.out.println("Lado A: " + ladoA + " metros");
        System.out.println("Lado B: " + ladoB + " metros");
        System.out.println("Area de la cancha: " + calcularArea() + " metros cuadrados");
    }
}
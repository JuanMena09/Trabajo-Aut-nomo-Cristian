public class Main {

    public static void main(String[] args) {

        EmpleadoTiempoCompleto empleado1 =
                new EmpleadoTiempoCompleto("Juan", 1500000, 200000);

        EmpleadoPorHoras empleado2 =
                new EmpleadoPorHoras("Carlos", 0, 80, 15000);

        System.out.println("EMPLEADO TIEMPO COMPLETO");
        empleado1.mostrarInformacion();
        empleado1.calcularPago();

        System.out.println("\nEMPLEADO POR HORAS");
        empleado2.mostrarInformacion();
        empleado2.calcularPago();
    }
}

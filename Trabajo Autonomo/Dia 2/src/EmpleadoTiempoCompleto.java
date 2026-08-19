public class EmpleadoTiempoCompleto extends Empleado {

    private double bonificacion;

    public EmpleadoTiempoCompleto(String nombre, double salario, double bonificacion) {
        super(nombre, salario);
        this.bonificacion = bonificacion;
    }

    public void calcularPago() {
        double pago = salario + bonificacion;
        System.out.println("Pago total: $" + pago);
    }
}
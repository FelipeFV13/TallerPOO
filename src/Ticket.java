public class Ticket {

    private String nombreYapellido;
    private double montoTotal;
    private double montoPorCuota;

    public Ticket(double montoTotal, double montoPorCuota, String nombreYapellido) {
        this.montoTotal = montoTotal;
        this.montoPorCuota = montoPorCuota;
        this.nombreYapellido = nombreYapellido;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "nombreYapellido='" + nombreYapellido + '\'' +
                ", montoTotal=" + montoTotal +
                ", montoPorCuota=" + montoPorCuota +
                '}';
    }
}

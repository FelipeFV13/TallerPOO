public class Datafono {

    public static final double RECARGO_POR_CUOTA = 0.03;
    public static  final int CANTIDAD_MIN_CUOTAS = 1;
    public static  final int CANTIDAD_MAX_CUOTAS = 6;

    public Ticket efectuarPago(TarjetaDeCredito tarjeta, double montoAbonar, int cantCuotas){
        Ticket elTicket = null;

        if(datosValidos(tarjeta, montoAbonar,cantCuotas)){
            double montoFinal = montoAbonar + montoAbonar * recargoSegunCuotas(cantCuotas);
            if(tarjeta.saldoDisponible(montoFinal)){
                tarjeta.descontar(montoFinal);
                String nombreTitular = tarjeta.nombreCompletoTitula();
                double montoTotal = montoFinal;
                double montoPorCuota = montoFinal/cantCuotas;

                elTicket = new Ticket(montoTotal, montoPorCuota, nombreTitular);
            }
        }

        return elTicket;
    }

    private boolean datosValidos(TarjetaDeCredito tarjetaDeCredito, double monto, int cant){
        boolean esTarjetaValida = tarjetaDeCredito != null;
        boolean esMontoValido = monto > 0;
        boolean canCuotasValidas = cant >= CANTIDAD_MIN_CUOTAS && cant <= CANTIDAD_MAX_CUOTAS;

        return esTarjetaValida && esMontoValido && canCuotasValidas;
    }

    private double recargoSegunCuotas(int cantCuotas){
        return (cantCuotas - 1) * RECARGO_POR_CUOTA;
    }
}

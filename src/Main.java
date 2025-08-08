//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Datafono datafono = new Datafono();
        Persona cliente1 = new Persona("10208262340", "Telesforo", "Martines", "3125262348", "tetema@gmail.cdom");
        TarjetaDeCredito tarjeta1 = new TarjetaDeCredito("Bancolombia", "6234578",15000, EntidadFinanciera.MASTERCARD, cliente1);

        System.out.println("Tarjeta antes del pago:");
        System.out.println(tarjeta1);

        System.out.println("Ticket tras pagar ...");
        Ticket ticketGenerado = datafono.efectuarPago(tarjeta1, 10000, 5);
        System.out.println(ticketGenerado);

        System.out.println("Tarjeta despues del pago:");
        System.out.println(tarjeta1);
    }
}
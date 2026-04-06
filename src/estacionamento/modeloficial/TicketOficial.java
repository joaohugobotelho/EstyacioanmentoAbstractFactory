package estacionamento.modeloficial;

import estacionamento.model.Ticket;
public class TicketOficial implements Ticket {
    public void calcularValor() {
        System.out.println("Isento de tarifa");
    }
}

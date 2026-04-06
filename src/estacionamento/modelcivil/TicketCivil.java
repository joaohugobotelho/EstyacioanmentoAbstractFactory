package estacionamento.modelcivil;
import estacionamento.model.Ticket;


public class TicketCivil  implements Ticket {
    public void calcularValor() {
        System.out.println("Tarifa: R$ 10/H");
    }
}

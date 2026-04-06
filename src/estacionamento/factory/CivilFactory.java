package estacionamento.factory;

import estacionamento.model.Ticket;
import estacionamento.model.Vaga;
import estacionamento.model.Veiculo;
import estacionamento.modelcivil.TicketCivil;
import estacionamento.modelcivil.VagaCivil;
import estacionamento.modelcivil.VeiculoCivil;

public class CivilFactory  implements EstacionamentoFactory {

    public Veiculo criarVeiculo() {
        return new VeiculoCivil();
    }

    public Vaga criarVaga(){
        return new VagaCivil();
    }

   public Ticket criarTicket() {
    return new TicketCivil();
    }
}

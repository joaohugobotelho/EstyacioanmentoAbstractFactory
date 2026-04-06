package estacionamento.factory;

import estacionamento.model.Ticket; // 👈 FALTAVA ESSE
import estacionamento.model.Vaga;
import estacionamento.model.Veiculo;

import estacionamento.modeloficial.TicketOficial;
import estacionamento.modeloficial.VagaOficial;
import estacionamento.modeloficial.VeiculoOficial;

public class OficialFactory implements EstacionamentoFactory {

    public Veiculo criarVeiculo() {
        return new VeiculoOficial();
    }
    
    public Vaga criarVaga() {
        return new VagaOficial();
    }

    public Ticket criarTicket() {
        return new TicketOficial();
    }
}
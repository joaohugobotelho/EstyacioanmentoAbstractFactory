package estacionamento.factory;

import estacionamento.model.Veiculo;
import estacionamento.model.Vaga;
import estacionamento.model.Ticket;

public interface EstacionamentoFactory {
    Veiculo criarVeiculo();
    Vaga criarVaga();
    Ticket criarTicket();
}

package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import estacionamento.model.Veiculo;
import estacionamento.model.Vaga;
import estacionamento.model.Ticket;
import estacionamento.modelcivil.VeiculoCivil;
import estacionamento.modelcivil.VagaCivil;
import estacionamento.modelcivil.TicketCivil;
import estacionamento.factory.EstacionamentoFactory;
import estacionamento.factory.CivilFactory;

public class CivilFactoryTest {

    @Test
    void deveCriarVeiculoCivil() {
        EstacionamentoFactory factory = new CivilFactory();

        Veiculo veiculo = factory.criarVeiculo();

        assertNotNull(veiculo);
        assertTrue(veiculo instanceof VeiculoCivil);
    }

    @Test
    void deveCriarVagaCivil() {
        EstacionamentoFactory factory = new CivilFactory();

        Vaga vaga = factory.criarVaga();

        assertNotNull(vaga);
        assertTrue(vaga instanceof VagaCivil);
    }

    @Test
    void deveCriarTicketCivil() {
        EstacionamentoFactory factory = new CivilFactory();

        Ticket ticket = factory.criarTicket();

        assertNotNull(ticket);
        assertTrue(ticket instanceof TicketCivil);
    }

    @Test
    void deveCriarTodosObjetosCivil() {
        EstacionamentoFactory factory = new CivilFactory();

        assertAll(
            () -> assertTrue(factory.criarVeiculo() instanceof VeiculoCivil),
            () -> assertTrue(factory.criarVaga() instanceof VagaCivil),
            () -> assertTrue(factory.criarTicket() instanceof TicketCivil)
        );
    }

    @Test
    void deveMostrarDadosCivil() {
    EstacionamentoFactory factory = new CivilFactory();

    Veiculo v = factory.criarVeiculo();
    Vaga vaga = factory.criarVaga();
    Ticket ticket = factory.criarTicket();

    System.out.println("=== TESTE CIVIL ===");
    System.out.println("Veiculo: " + v.getClass().getSimpleName());
    System.out.println("Vaga: " + vaga.getClass().getSimpleName());
    System.out.println("Ticket: " + ticket.getClass().getSimpleName());

    v.exibirTipo();
    vaga.tipoVaga();
    ticket.calcularValor();
}
}
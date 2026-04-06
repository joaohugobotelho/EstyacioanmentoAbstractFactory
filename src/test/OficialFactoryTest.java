package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import estacionamento.factory.EstacionamentoFactory;
import estacionamento.factory.OficialFactory;        

import estacionamento.model.Veiculo;
import estacionamento.model.Vaga;
import estacionamento.model.Ticket;

import estacionamento.modeloficial.VeiculoOficial;
import estacionamento.modeloficial.VagaOficial;
import estacionamento.modeloficial.TicketOficial;

public class OficialFactoryTest {

    @Test
    void deveCriarVeiculoOficial() {
        EstacionamentoFactory factory = new OficialFactory();

        Veiculo veiculo = factory.criarVeiculo();

        assertNotNull(veiculo);
        assertTrue(veiculo instanceof VeiculoOficial);
    }

    @Test
    void deveCriarVagaOficial() {
        EstacionamentoFactory factory = new OficialFactory();

        Vaga vaga = factory.criarVaga();

        assertNotNull(vaga);
        assertTrue(vaga instanceof VagaOficial);
    }

    @Test
    void deveCriarTicketOficial() {
        EstacionamentoFactory factory = new OficialFactory();

        Ticket ticket = factory.criarTicket();

        assertNotNull(ticket);
        assertTrue(ticket instanceof TicketOficial);
    }

    @Test
    void deveCriarTodosObjetosOficial() {
        EstacionamentoFactory factory = new OficialFactory();
        assertAll(
            () -> assertTrue(factory.criarVeiculo() instanceof VeiculoOficial),
            () -> assertTrue(factory.criarVaga() instanceof VagaOficial),
            () -> assertTrue(factory.criarTicket() instanceof TicketOficial)
            
        );
    }
    @Test
    void deveMostrarDadosOficial() {
        EstacionamentoFactory factory = new OficialFactory();

        Veiculo v = factory.criarVeiculo();
        Vaga vaga = factory.criarVaga();
        Ticket ticket = factory.criarTicket();

        System.out.println("TESTE OFICIAL (PRF)");
        System.out.println("Veiculo: " + v.getClass().getSimpleName());
        System.out.println("Vaga: " + vaga.getClass().getSimpleName());
        System.out.println("Ticket: " + ticket.getClass().getSimpleName());

        System.out.println("EXECUTANDO MÉTODOS");

        v.exibirTipo();
        vaga.tipoVaga();
        ticket.calcularValor();

        System.out.println("------------");

        assertTrue(v instanceof VeiculoOficial);
        assertTrue(vaga instanceof VagaOficial);
        assertTrue(ticket instanceof TicketOficial);
    }
    
}
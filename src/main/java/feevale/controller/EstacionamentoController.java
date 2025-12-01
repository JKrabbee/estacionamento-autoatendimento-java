package feevale.controller;

import feevale.model.Atendimento;
import feevale.model.StatusAtendimento;
import feevale.model.TicketEstacionamento;

import java.util.ArrayList;
import java.util.List;

public class EstacionamentoController {
    private List<Atendimento> listaAtendimentos;
    private int contadorId;
    private static final double VALOR_HORA_PADRAO = 10.0;

    public EstacionamentoController() {
        this.listaAtendimentos = new ArrayList<>();
        this.contadorId = 1;
    }

    public Atendimento entradaVeiculo(String placa) {
        TicketEstacionamento novoTicket = new TicketEstacionamento(contadorId++, placa, VALOR_HORA_PADRAO);
        
        novoTicket.iniciarAtendimento();
        listaAtendimentos.add(novoTicket);
        
        System.out.println("Veículo " + placa + " entrou. Ticket #" + novoTicket.getId());
        return novoTicket;
    }

    public Atendimento buscarTicket(int id) {
        for (Atendimento a : listaAtendimentos) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }

    public double consultarValor(int id) {
        Atendimento ticket = buscarTicket(id);
        if (ticket == null) return 0.0;
        
        return ticket.calcularTotal();
    }

    public boolean realizarPagamento(int id) {
        Atendimento ticket = buscarTicket(id);

        if (ticket != null && ticket.getStatus() == StatusAtendimento.EM_ABERTO) {
            ticket.registrarPagamento();
            System.out.println("Ticket #" + id + " pago com sucesso!");
            return true;
        }
        return false;
    }

    public boolean saidaVeiculo(int id) {
        Atendimento ticket = buscarTicket(id);
        
        if (ticket != null && ticket.getStatus() == StatusAtendimento.PAGO) {
            if (ticket instanceof TicketEstacionamento) {
                ((TicketEstacionamento) ticket).registrarSaida();
            } else {
                ticket.finalizarAtendimento();
            }
            System.out.println("Saída liberada para Ticket #" + id);
            return true;
        }
        
        System.out.println("ERRO: Ticket #" + id + " não está pago ou não existe.");
        return false;
    }

    public List<Atendimento> getHistorico() {
        return listaAtendimentos;
    }
}
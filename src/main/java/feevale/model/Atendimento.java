package feevale.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Atendimento {
    
    private int id;
    private LocalDateTime dataEntrada;
    private StatusAtendimento status;

    public Atendimento(int id) {
        this.id = id;
        this.status = StatusAtendimento.EM_ABERTO;
    }

    public void iniciarAtendimento() {
        this.dataEntrada = LocalDateTime.now();
    }

    public void finalizarAtendimento() {
        this.status = StatusAtendimento.FINALIZADO;
    }

    public void registrarPagamento() {
        this.status = StatusAtendimento.PAGO;
    }

    public abstract double calcularTotal();

    // Getters
    public int getId() {
        return id;
    }

    public LocalDateTime getDataEntrada() {
        return dataEntrada;
    }
    
    public StatusAtendimento getStatus() {
        return status;
    }
    
    public String getDataEntradaFormatada() {
        if (dataEntrada == null) return "--";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return dataEntrada.format(formatter);
    }
}
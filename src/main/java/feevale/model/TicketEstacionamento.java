package feevale.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class TicketEstacionamento extends Atendimento {

    private String placa;
    private LocalDateTime dataSaida;
    private double valorHora;

    public TicketEstacionamento(int id, String placa, double valorHora) {
        super(id);
        this.placa = placa;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularTotal() {
        LocalDateTime horaFim = (dataSaida != null) ? dataSaida : LocalDateTime.now();
        
        if (getDataEntrada() == null) return 0.0;

        long minutos = Duration.between(getDataEntrada(), horaFim).toMinutes();

        if (minutos < 60) minutos = 60;
        
        double horasCobrar = Math.ceil(minutos / 60.0);
        
        return horasCobrar * valorHora;
    }

    public long getTempoPermanencia() {
        if (getDataEntrada() == null) return 0;
        return Duration.between(getDataEntrada(), LocalDateTime.now()).toMinutes();
    }

    // Getters e Setters específicos
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }
    
    public void registrarSaida() {
        this.dataSaida = LocalDateTime.now();
        finalizarAtendimento(); // Método da classe pai
    }
}
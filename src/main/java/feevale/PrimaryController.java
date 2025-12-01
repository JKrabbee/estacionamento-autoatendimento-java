package feevale;

import feevale.controller.EstacionamentoController;
import feevale.model.Atendimento;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class PrimaryController {
    private final EstacionamentoController estacionamento = new EstacionamentoController();

    @FXML private TextField txtPlaca;
    @FXML private TextField txtTicketId;
    @FXML private Label lblResultadoValor;
    @FXML private TextArea txtLog;

    @FXML
    private void handleEntrada() {
        String placa = txtPlaca.getText();
        if (placa == null || placa.trim().isEmpty()) {
            mostrarAlerta("Erro", "Por favor, digite uma placa!");
            return;
        }

        Atendimento novo = estacionamento.entradaVeiculo(placa);
        
        // Feedback para o usuário
        log("ENTRADA: Veículo " + placa + " | Ticket #" + novo.getId());
        mostrarAlerta("Sucesso", "Ticket #" + novo.getId() + " gerado para " + placa);
        txtPlaca.clear();
    }

    @FXML
    private void handleConsultar() {
        try {
            int id = lerIdTicket();
            double valor = estacionamento.consultarValor(id);
            Atendimento ticket = estacionamento.buscarTicket(id);
            
            if (ticket == null) {
                 mostrarAlerta("Erro", "Ticket não encontrado.");
                 return;
            }

            lblResultadoValor.setText(String.format("R$ %.2f", valor));
            log("CONSULTA: Ticket #" + id + " | Valor atual: R$ " + valor);
            
        } catch (NumberFormatException e) {
            mostrarAlerta("Erro", "Digite um número válido para o Ticket.");
        }
    }

    @FXML
    private void handlePagamento() {
        try {
            int id = lerIdTicket();
            boolean sucesso = estacionamento.realizarPagamento(id);
            
            if (sucesso) {
                mostrarAlerta("Sucesso", "Pagamento do Ticket #" + id + " realizado!");
                log("PAGAMENTO: Ticket #" + id + " regularizado.");
                lblResultadoValor.setText("PAGO");
            } else {
                mostrarAlerta("Atenção", "Ticket inexistente, já pago ou finalizado.");
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Erro", "ID inválido.");
        }
    }
    
    @FXML
    private void handleSaida() {
         try {
            int id = lerIdTicket();
            boolean sucesso = estacionamento.saidaVeiculo(id);
            
            if (sucesso) {
                mostrarAlerta("Sucesso", "Cancela aberta! Volte sempre.");
                log("SAÍDA: Ticket #" + id + " finalizado.");
                lblResultadoValor.setText("---");
            } else {
                mostrarAlerta("Bloqueado", "Saída não permitida. O ticket foi pago?");
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Erro", "ID inválido.");
        }
    }

    private int lerIdTicket() throws NumberFormatException {
        return Integer.parseInt(txtTicketId.getText());
    }

    private void log(String msg) {
        txtLog.appendText(msg + "\n");
    }

    private void mostrarAlerta(String titulo, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
Sistema de Autoatendimento - Estacionamento Feevale
===================================================

Este projeto é um sistema de software desenvolvido como Trabalho Final da disciplina de **Programação I**. O objetivo é simular um quiosque de autoatendimento para um estacionamento rotativo, aplicando conceitos fundamentais de Orientação a Objetos.

📋 Funcionalidades
------------------

O sistema permite simular o fluxo completo de um veículo no estacionamento:

1.  **Entrada (Totem):**
    
    *   Geração de ticket único com registro de hora de entrada.
        
    *   Validação de placa obrigatória.
        
2.  **Consulta de Preço:**
    
    *   Cálculo automático do valor com base no tempo de permanência.
        
    *   Regra de negócio: Tolerância/Cobrança mínima de 1 hora.
        
3.  **Pagamento:**
    
    *   Simulação de pagamento do ticket.
        
    *   Mudança de status de EM\_ABERTO para PAGO.
        
4.  **Saída (Cancela):**
    
    *   Validação se o ticket está pago antes de liberar a saída.
        
    *   Encerramento do ciclo de vida do atendimento (FINALIZADO).
        

🛠️ Tecnologias Utilizadas
--------------------------

*   **Linguagem:** Java (JDK 21)
    
*   **Interface Gráfica:** JavaFX
    
*   **Gerenciamento de Dependências:** Maven
    
*   **Conceitos de OO:**
    
    *   _Herança:_ Classe TicketEstacionamento herda de Atendimento.
        
    *   _Polimorfismo:_ Cálculo de valor sobrescrito (calcularTotal).
        
    *   _Encapsulamento:_ Atributos privados e acesso via Controller.
        
    *   _Abstração:_ Classe abstrata Atendimento definindo o contrato.
        

🚀 Como Executar o Projeto
--------------------------

### Pré-requisitos

*   Java JDK 11 ou superior instalado.
    
*   Maven instalado (ou usar o wrapper do projeto).
    

### Passos

1.  `git clone https://github.com/JKrabbee/estacionamento-autoatendimento-java.git`
    
2.  `cd estacionamento-autoatendimento-java`
    
3.  mvn clean javafx:run
    

📂 Estrutura do Projeto
-----------------------

A organização dos pacotes segue o padrão MVC (Model-View-Controller):

*   src/main/java/feevale/model: Classes de domínio (Atendimento, TicketEstacionamento, StatusAtendimento).
    
*   src/main/java/feevale/controller: Lógica de negócio (EstacionamentoController).
    
*   src/main/resources/feevale: Arquivos de interface (.fxml) e estilos (.css).
    

👥 Autores
----------

*   **João Krabbe** - _Desenvolvimento e Modelagem_
    

_Trabalho desenvolvido para a disciplina de Programação I._

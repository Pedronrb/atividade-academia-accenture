package acc.br.GenAi;

import acc.br.GenAi.service.ChatService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import javax.swing.JOptionPane;

@Component
@ConditionalOnProperty(prefix = "app.cli", name = "enabled", havingValue = "true")
public class Runner implements CommandLineRunner {

    @Autowired
    private ChatService chatService;

    @Override
    public void run(String... args) throws Exception {
        String prompt = JOptionPane.showInputDialog(null, "Digite sua pergunta para a IA:", 
                        "Desafio Spring AI", JOptionPane.QUESTION_MESSAGE);

        if (prompt != null && !prompt.isEmpty()) {
            try {
                String resposta = chatService.conversarComIA(prompt);

                JOptionPane.showMessageDialog(null, resposta, "Resposta da IA", JOptionPane.INFORMATION_MESSAGE);
                
                System.out.println("Processo concluído: Dados persistidos no H2.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro ao processar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
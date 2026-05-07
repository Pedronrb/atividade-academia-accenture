package acc.br.GenAi.service;

import acc.br.GenAi.model.PromptResponse;
import acc.br.GenAi.repository.PromptRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;
    private final PromptRepository promptRepository;

    public ChatService(ChatClient.Builder builder,
                       PromptRepository promptRepository) {

        this.chatClient = builder.build();
        this.promptRepository = promptRepository;
    }

    public String conversarComIA(String userPrompt) {

        String aiResponse = chatClient.prompt()
                .user(userPrompt)
                .call()
                .content();

        PromptResponse historico =
                new PromptResponse(userPrompt, aiResponse);

        promptRepository.save(historico);

        return aiResponse;
    }
}
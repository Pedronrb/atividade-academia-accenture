package acc.br.GenAi.controller;

import acc.br.GenAi.model.PromptResponse;
import acc.br.GenAi.repository.PromptRepository;
import acc.br.GenAi.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;
    private final PromptRepository promptRepository;

    public ChatController(ChatService chatService, PromptRepository promptRepository) {
        this.chatService = chatService;
        this.promptRepository = promptRepository;
    }

    @PostMapping
    public ResponseEntity<ChatResponse> conversar(@RequestBody ChatRequest request) {
        if (request == null || request.prompt() == null || request.prompt().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        String resposta = chatService.conversarComIA(request.prompt());
        return ResponseEntity.ok(new ChatResponse(resposta));
    }

    @GetMapping("/historico")
    public List<PromptResponse> historico() {
        return promptRepository.findAll();
    }

    public record ChatRequest(String prompt) {
    }

    public record ChatResponse(String response) {
    }
}

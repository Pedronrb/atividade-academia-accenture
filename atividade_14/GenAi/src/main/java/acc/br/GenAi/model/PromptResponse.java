package acc.br.GenAi.model;

import jakarta.persistence.*;

@Entity
public class PromptResponse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "CLOB")
    private String prompt;

    @Column(columnDefinition = "CLOB")
    private String response;

    public PromptResponse() {
    }

    public PromptResponse(String prompt, String response) {
        this.prompt = prompt;
        this.response = response;
    }

    public Long getId() {
        return id;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }
}
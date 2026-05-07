package acc.br.GenAi.repository;

import acc.br.GenAi.model.PromptResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromptRepository extends JpaRepository<PromptResponse, Long> {
}
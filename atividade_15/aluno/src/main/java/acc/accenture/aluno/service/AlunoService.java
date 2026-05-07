package acc.accenture.aluno.service;

import acc.accenture.aluno.model.Aluno;
import acc.accenture.aluno.repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor // Gera o construtor para o campo 'final' abaixo 
public class AlunoService {

    private final AlunoRepository repository; // Injeção via construtor (mais seguro)

    public Aluno salvar(Aluno aluno) {
        return repository.save(aluno);
    }

    public List<Aluno> listarTodos() {
        return repository.findAll();
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
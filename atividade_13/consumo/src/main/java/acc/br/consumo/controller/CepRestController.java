package acc.br.consumo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import acc.br.consumo.interfaces.CepService;
import acc.br.consumo.model.Endereco;
import acc.br.consumo.repository.EnderecoRepository;

@Controller
public class CepRestController {

    @Autowired
    private CepService cepService;

    @Autowired
    private EnderecoRepository repository;

    @GetMapping("{cep}")
    public String getCep(@PathVariable("cep") String cep, Model model) {
        try {
            Endereco enderecoApi = cepService.buscaEnderecoPorCep(cep);

            if (enderecoApi != null && enderecoApi.getCep() != null) {
                repository.save(enderecoApi);

                Endereco enderecoDoBanco = repository.findById(enderecoApi.getCep()).orElse(null);

                model.addAttribute("endereco", enderecoDoBanco);
                return "endereco";
            }
        } catch (Exception e) {
            return "error";
        }
        return "error";
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }
}
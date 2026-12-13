package augustosls.simplificado.service;

import augustosls.simplificado.domain.Endereco;
import augustosls.simplificado.dto.endereco.EnderecoCadastroDTO;
import augustosls.simplificado.dto.endereco.EnderecoListarDTO;
import augustosls.simplificado.repository.EnderecoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EnderecoService {

    @Autowired
    private EnderecoRepository repository;

    public EnderecoListarDTO cadastrar(EnderecoCadastroDTO dados){
        var endereco = new Endereco(dados);
        repository.save(endereco);

        return new EnderecoListarDTO(endereco);
    }

    public Page<EnderecoListarDTO> listar(Pageable page){
        return repository.findAll(page).map(EnderecoListarDTO::new);
    }

}

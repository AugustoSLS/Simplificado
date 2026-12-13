package augustosls.simplificado.service;

import augustosls.simplificado.domain.Departamento;
import augustosls.simplificado.dto.departamento.DepartamentoCadastroDTO;
import augustosls.simplificado.dto.departamento.DepartamentoListarDTO;
import augustosls.simplificado.repository.DepartamentoRepository;
import augustosls.simplificado.repository.EnderecoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartamentoService {

    @Autowired
    private DepartamentoRepository repository;

    @Autowired
    private EnderecoRepository eRepository;

    public DepartamentoListarDTO cadastrar(DepartamentoCadastroDTO dados){
        var endereco = eRepository.findById(dados.enderecoId()).orElse(null);
        var departamento = new Departamento(dados, endereco);
        repository.save(departamento);

        return new DepartamentoListarDTO(departamento);
    }

    public Page<DepartamentoListarDTO> listar(Pageable page){
        return repository.findAll(page).map(DepartamentoListarDTO::new);
    }
}

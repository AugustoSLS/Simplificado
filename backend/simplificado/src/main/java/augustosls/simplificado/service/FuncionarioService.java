package augustosls.simplificado.service;

import augustosls.simplificado.domain.Funcionario;
import augustosls.simplificado.dto.funcionario.FuncionarioAtualizarDadosDTO;
import augustosls.simplificado.dto.funcionario.FuncionarioCadastrarDTO;
import augustosls.simplificado.dto.funcionario.FuncionarioListarDTO;
import augustosls.simplificado.repository.DepartamentoRepository;
import augustosls.simplificado.repository.FuncionarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FuncionarioService {

    @Autowired
    private final FuncionarioRepository repository;

    @Autowired
    private final DepartamentoRepository departamentoRepository;

    public FuncionarioListarDTO cadastrar(FuncionarioCadastrarDTO dados){
        var departamento = departamentoRepository
                .findById(dados.departamentoId())
                .orElseThrow(() -> new RuntimeException("Departamento não encontrado"));
        var funcionario = new Funcionario(dados, departamento);
        repository.save(funcionario);

        return new FuncionarioListarDTO(funcionario);
    }

    public FuncionarioListarDTO atualizar(FuncionarioAtualizarDadosDTO dados) {
        var funcionario = repository.getReferenceById(dados.funcional());
        funcionario.atualizarInformacoes(dados);

        if (dados.departamentoID() != null) {
            var departamento = departamentoRepository.getReferenceById(dados.departamentoID());
            funcionario.setDepartamento(departamento);
        }

        return new FuncionarioListarDTO(funcionario);
    }

    public Page<FuncionarioListarDTO> listar(Pageable pageable){
        return repository.findAllByAtivoTrue(pageable).map(FuncionarioListarDTO::new);
    }
}

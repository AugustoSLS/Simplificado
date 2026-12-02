package augustosls.simplificado.dto.funcionario;

import augustosls.simplificado.domain.Funcionario;

public record FuncionarioListarDTO(

        Long funcional,
        String nome,
        String email,
        Boolean ativo,
        Long departamentoId,
        String nomeDepartamento,
        Long centroCusto
) {

    public FuncionarioListarDTO(Funcionario funcionario){
        this(funcionario.getFuncional(), funcionario.getNome(), funcionario.getEmail(), funcionario.isAtivo(),
                funcionario.getDepartamento().getId(), funcionario.getDepartamento().getNome(), funcionario.getDepartamento().getCentroCusto());
    }
}

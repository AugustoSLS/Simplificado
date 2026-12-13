package augustosls.simplificado.dto.funcionario;

import augustosls.simplificado.domain.Funcionario;
import augustosls.simplificado.enums.NivelAcessoEnum;
import augustosls.simplificado.enums.PerfilEnum;

public record FuncionarioListarDTO(

        Long funcional,
        String nome,
        String email,
        Boolean ativo,
        PerfilEnum perfil,
        NivelAcessoEnum acesso,
        Long departamentoId,
        String nomeDepartamento,
        Long centroCusto
) {

    public FuncionarioListarDTO(Funcionario funcionario){
        this(funcionario.getFuncional(), funcionario.getNome(), funcionario.getEmail(), funcionario.isAtivo(), funcionario.getPerfil(), funcionario.getAcesso(),
                funcionario.getDepartamento().getId(), funcionario.getDepartamento().getNome(), funcionario.getDepartamento().getCentroCusto());
    }
}

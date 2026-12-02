package augustosls.simplificado.dto.funcionario;

public record FuncionarioAtualizarDadosDTO(

        Long funcional,
        String nome,
        String email,
        Long departamentoID
) {
}

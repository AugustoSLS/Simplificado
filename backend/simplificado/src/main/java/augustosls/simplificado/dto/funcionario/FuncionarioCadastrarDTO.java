package augustosls.simplificado.dto.funcionario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FuncionarioCadastrarDTO(

        @NotBlank
        String nome,

        @NotBlank
        @Email
        String email,

        @NotNull
        Long departamentoId
) {
}

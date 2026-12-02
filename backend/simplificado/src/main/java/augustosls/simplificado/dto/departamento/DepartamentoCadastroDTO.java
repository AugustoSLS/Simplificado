package augustosls.simplificado.dto.departamento;

import augustosls.simplificado.domain.Endereco;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DepartamentoCadastroDTO(

        @NotNull @Positive
        Long id,

        @NotBlank
        String nome,

        @NotNull @Positive
        Long centroCusto,

        @NotNull@Positive
        Endereco enderecoId
) {
}

package augustosls.simplificado.dto.endereco;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record EnderecoCadastroDTO(

        @NotBlank
        @Pattern(regexp = "[A-Za-z]{2}", message = "UF deve ter 2 letras")
        String uf,

        @NotBlank
        String cidade,

        @NotBlank
        String bairro,

        @NotBlank
        String rua,

        @NotBlank
        String numero,

        String complemento,

        @NotBlank
        @Pattern(regexp = "\\d{5}-?\\d{3}", message = "CEP inválido")
        String cep
) {
}

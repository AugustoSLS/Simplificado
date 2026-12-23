package augustosls.simplificado.dto.celulares;


import augustosls.simplificado.enums.EquipeResponsavelEnum;
import augustosls.simplificado.enums.StatusFormularioEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FormCelularesCadastroDTO(

        @NotNull
        Long analista,

        @NotNull
        Long funcionario,

        @NotBlank
        String telefone,

        @NotNull
        Long categoria,

        @NotNull
        Long subcategoria,

        @NotNull
        Long resolucao,

        @NotBlank
        String descricao,

        @NotNull
        EquipeResponsavelEnum equipe,

        @NotNull
        StatusFormularioEnum status
) {
}

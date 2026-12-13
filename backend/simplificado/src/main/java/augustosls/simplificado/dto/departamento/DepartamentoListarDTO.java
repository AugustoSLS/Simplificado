package augustosls.simplificado.dto.departamento;

import augustosls.simplificado.domain.Departamento;

public record DepartamentoListarDTO(
        Long id,
        String nome,
        Long centroCusto,

        Long enderecoId,
        String uf,
        String cidade,
        String bairro,
        String rua,
        String numero,
        String complemento,
        String cep

) {

    public DepartamentoListarDTO(Departamento dados){
        this(dados.getId(), dados.getNome(), dados.getCentroCusto(),
                dados.getEndereco().getId(), dados.getEndereco().getUf(),
                dados.getEndereco().getCidade(), dados.getEndereco().getBairro(),
                dados.getEndereco().getRua(), dados.getEndereco().getNumero(),
                dados.getEndereco().getComplemento(), dados.getEndereco().getCep());
    }
}

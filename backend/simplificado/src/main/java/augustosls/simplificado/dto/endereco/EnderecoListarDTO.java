package augustosls.simplificado.dto.endereco;

import augustosls.simplificado.domain.Endereco;

public record EnderecoListarDTO(
        Long id,
        String uf,
        String cidade,
        String bairro,
        String rua,
        String numero,
        String complemento,
        String cep) {

    public EnderecoListarDTO(Endereco dados){
        this(dados.getId(), dados.getUf(), dados.getCidade(), dados.getBairro(), dados.getRua(), dados.getNumero(), dados.getComplemento(), dados.getCep());
    }
}

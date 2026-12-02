package augustosls.simplificado.domain;

import augustosls.simplificado.dto.departamento.DepartamentoCadastroDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Table(name = "departamentos")
@Entity(name = "Departamento")
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class Departamento {

    @Id
    private Long id;

    private String nome;
    private Long centroCusto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "endereco_id")
    private Endereco endereco;

    public Departamento(DepartamentoCadastroDTO dados, Endereco endereco) {
        this.id = dados.id();
        this.nome = dados.nome();
        this.centroCusto = dados.centroCusto();
        this.endereco = endereco;
    }
}

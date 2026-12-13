package augustosls.simplificado.domain;

import augustosls.simplificado.dto.funcionario.FuncionarioAtualizarDadosDTO;
import augustosls.simplificado.dto.funcionario.FuncionarioCadastrarDTO;
import augustosls.simplificado.enums.NivelAcessoEnum;
import augustosls.simplificado.enums.PerfilEnum;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

@Table(name = "funcionarios")
@Entity(name = "Funcionario")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Funcionario {

    @Id @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long funcional;

    @Setter
    private String nome;

    @Setter
    private String email;

    @Setter
    private boolean ativo;

    @Setter
    @Enumerated(EnumType.STRING)
    private PerfilEnum perfil = PerfilEnum.FUNCIONARIO;

    @Setter
    @Enumerated(EnumType.STRING)
    private NivelAcessoEnum acesso;

    @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "departamento_id")
    private Departamento departamento;

    public Funcionario(FuncionarioCadastrarDTO dados, Departamento departamento) {
        this.ativo = true;
        this.nome = dados.nome();
        this.email = dados.email();
        this.departamento = departamento;
    }

    public void atualizarInformacoes(@Valid FuncionarioAtualizarDadosDTO dados){
        if(dados.nome() != null){
            this.nome = dados.nome();
        }
        if(dados.email() != null){
            this.email = dados.email();
        }
        // departamento é atualizado na camada de service
    }

    public void excluir() {
        this.ativo = false;
    }
}
